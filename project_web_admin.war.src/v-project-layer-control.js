Vue.component('v-project-layer-control', {
    props: {
        params: Object
    },
    data: function () {
        return {
            loaded: null, feature: null, el: null, data: null, address: null, features: [], map: null, source: null,
            overlay:null,filterOverlay:null,query:null,show:false
        }
    },
    created: function () {
        var me = this;
        me.$parent.$on('beforeBuild', function (m) {
            me.el = me.$el;
            me.filterOverlay=new ol.Overlay({
                element:me.$el,
                positioning: 'bottom-right'
            });
        });
        me.$parent.$on('build', function (m) {
            me.map = m;
            var tooltip=document.createElement("div");
            tooltip.className="x-tooltip";
            tooltip.style.background='rgb(255,255,255,0.7)';
            document.body.appendChild(tooltip);
            m.addOverlay(me.overlay = new ol.Overlay({
                element: tooltip,
                offset: [0, 40],
                positioning: 'bottom-center'
            }));
            me.el.className = 'ol-control';
            m.addControl(new ol.control.Control({element:me.el}));
            var l=new ol.layer.Vector({
                source: me.source = new ol.source.Vector({
                    features: me.features
                }),
                style:function(f){
                    return new ol.style.Style({
                        image: new ol.style.Circle({
                            radius: 10,	
                            stroke: new ol.style.Stroke({
                                color: f.values_.data.moved?'orange':'green',
                                width: 2
                            }),
                            fill: new ol.style.Fill({
                                color: f.values_.data.moved?'yellow':'#baffba'
                            })
                        })
                    })
                }
            });
            l.onChange=function(f){
                me.$emit('change',f);
            };
            m.addLayer(l);
        });
    },
    methods: {
        save(){
            var me=this;
            var features = me.source.getFeatures();
            var moved=[];
            var movedMap={};
            for (var i=0;i<features.length;i++) {
                var f = features[i];
                var data=f.values_.data;
                if(data.moved){
                    moved.push({id:data[5],lon:data.longitud,lat:data.latitud});
                    movedMap[data[5]]=f;
                }
            }
            axios.post("/admin/project/api/project/coordinates",moved).then(function(r){
                for (var i=0;i<moved.length;i++) {
                    movedMap[moved[i].id].values_.data.moved=false;
                }
                me.source.dispatchEvent('change'); 
            });
        },
        search() {
            var me = this;
            me.source.clear();
            var p=me.params?me.params:{};
            if(me.query)p.query=me.query;
            axios.get("/admin/project/api/project/project-infrastructura-position-list",{params: p}).then(function (r) {
                var d=r.data.data?r.data.data:r.data;
                for(var i=0;i<d.length;i++){
                    d[i].moved=!(parseFloat(d[i][1])<0);
                }
                me.data = d;
                me.show=true;
            });
        },
        onChange(f){
            this.$emit('change',f);
        },
        poner(item) {
            var me = this;
            var layer=getLayerById(me.map,'proyectLayer');
            var features=layer.getSource().getFeatures();
            for (var i in features) {
                var feature = features[i];
                if(feature.values_.data[5]===item[5])item.feature=feature;
            }
            var c = [parseFloat(item[1]), parseFloat(item[2])];
            var zoom=17;
            if (!item.feature) {
                if (isNaN(c[0])||isNaN(c[1])||c[0]>=0||c[1]>=0) {
                    c = me.map.getView().getCenter();
                    zoom=me.map.getView().getZoom();
                    var cc = ol.proj.toLonLat(c);
                    item.longitud=cc[0];
                    item.latitud=cc[1];
                }else{
                    c=ol.proj.fromLonLat(c);
                }
                var f = new ol.Feature({
                    geometry: new ol.geom.Point(c),
                    data: item
                });
                me.source.addFeature(f);
                item.feature = f;
                var translateIteraction = new ol.interaction.Translate({
                    features: new ol.Collection([f])
                });
                translateIteraction.on('translating', function (evt) {
                    //me.overlay.element.children[0].textContent=f.values_.data[6];
                    //tooltip.text(f.get('direccion')).fadeIn();
                    //me.overlay.setPosition(evt.coordinate);
                });
                translateIteraction.on('translateend', function (e) {
                    var data=f.values_.data;
                    var c = ol.proj.toLonLat(e.coordinate);
                    data.longitud=c[0];
                    data.latitud=c[1];
                    data.moved=true;
                    me.source.dispatchEvent('change');
                });
                me.map.addInteraction(translateIteraction);
            }
            layer.onSelect({feature:item.feature,map:me.map});me.show=false;
            /*me.map.getView().animate({
                center: item.feature.getGeometry().getCoordinates(),
                zoom: zoom, //map.getView().getZoom() + 1,
                duration: 500
            }, function () {
                layer.getSource().dispatchEvent('change');
                
                //m.$children[0].open(evt);
            });*/
        }
    },
    template: '<div style="position: absolute;right: 39px;top: 9px;width: 200px;position: absolute;right: 36px;top: 8px;width: 240px;">' +//194
            '<div style="position: relative;"><input style="width: calc(100% - 12px);padding: 4px;" v-model="query" v-on:keyup.enter.stop.prevent="search" />'+
            '<v-button style="padding: 4px 0px;width: 32px;right: 0px;top: 1px;height: auto;background: transparent;border: 0px;display: inline-block;position: absolute;" v-on:click="search" icon="fa-search"/>' +
            '</div>'+
            '<div v-if="show" style="max-height:300px;overflow-y:auto">' +
            '<div v-for="item in data" v-on:click="poner(item)" style="cursor:pointer;padding:5px;border:1px solid gray;border-radio:3px;background-color:white" v-bind:class="{yellow:item.moved}">' +
            '{{item[6]}}</div><div style="padding:5px;border:1px solid gray;" v-if="data&&data.length==0">No se encontraron registros.</div></div></div>'
});
