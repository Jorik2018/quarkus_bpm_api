Vue.component('committee',{
    props: {
        value: {
            proyect: Object
        }
    },
    data:function(){
        return {
            member:null,
            members:[]
        }
    },
    methods:{
        sort(a, b) {
                if (a.fullName < b.fullName)return -1;
                else if (a.fullName > b.fullName)return 1;
                else return 0
            },
        add(){
            var me=this;
            var item=me.member;
            
            //var item=me.$children[0].$children[0].getSelectedItem();
            var j=-1;
            if(item&&item.people)item={code:item.people.code,fullName:item.people.fullName};
            for(var i=0;i<me.members.length;i++){
                if(me.members[i].code===item.code){j=i;break;}
            }
            if(j<0)me.members.push(item);
            me.members.sort(me.sort);
            me.member=null;
          
            me.$emit('input', me.members);
        }
    },
    mounted:function(){
        /*var me=this;
        axios.get('/admin/infrastructure/api/project/'+me.$attrs.proyect.id+'/members',{})
            .then(function (r) {
                var d=r.data;
                for(var i=0;i<d.length;i++){
                    me.members.push({id:d[i][0].peopleId,fullName:d[i][1]});
                }
                me.members.sort(me.sort);
                me.member=null;
                me.value=me.members;
                me.$emit('input', me.value);
            })
            .catch(me.error);*/
    },
    template:'<div>'+
'<v-autocomplete v-model="member" v-on:input="add" src="/admin/rh/api/employee" label="people.fullName">'+
            '<template v-slot="{row}">'+
            '{{row.people.code}}: {{row.people.fullName}}'+
            '</template>'+
            '</v-autocomplete>'+
            '<div class="right" style="padding:10px 0px">'+
            '<v-button icon="fa-plus" v-on:click.prevent="add" v-bind:disabled="!member">Agregar Integrante</v-button></div>'+
            '<div style="border:1px solid #0f62ac;background-color:#e0f0ff; padding:5px" v-for="member in members">{{member.code}}: {{member.fullName}}</div>'+
            '</div>'
});