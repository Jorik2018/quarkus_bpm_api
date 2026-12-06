Vue.component('contractor',{
    props: {
        value: {
            proyect: Object
        }
    },
    data:function(){
        return {
            value:null,
            people:null,
            result:[],
            show:false,
            form:null,
            config:null,
            selected:null
        }
    },
    methods:{
        sort(a, b) {
                if (a.fullName < b.fullName)return -1;
                else if (a.fullName > b.fullName)return 1;
                else return 0
            },
        add(c){
            var me=this;
            me.form=!c?{}:null;
            me.$emit('input', me.form);
        },
        select(item,i){
            var me=this;
            me.selected=i;
            me.$emit('input',item);
            console.log(me.people=item.code);
        },
        find:function(){
            var me=this;
            axios.get('/admin/directory/api/people/0/20',{params:{people:me.people}})
                .then(function (r) {
                    me.result=r.data;
                    me.form=null;
                    me.$emit('input', me.form);
                })
                .catch(me.error);
        }
    
    },
    mounted:function(){
        this.config=this.$attrs.proyect;
    },
    template:'<div required="required" :value="value" v-bind:disabled="form" >'+
                '<input v-bind:title="JSON.stringify(config.ext.activity.ext)" v-bind:disabled="form" v-bind:required="!form" placeholder="Ingrese mas de tres caracteres" style="text-align:center" v-model="people"/>'+
                '<div class="right" style="padding:10px 0px">'+
                    '<button v-on:click.prevent="find" v-bind:disabled="!(people&&people.length>2)">Buscar</button>'+
                    '<button style="width:30px" v-if="!form" v-on:click.prevent="add()">+</button>'+
                    '<button style="width:30px" v-if="form" v-on:click.prevent="add(1)">-</button>'+
                '</div>'+
                '<div v-if="form" class="v-panel">'+
                    '<label>Documento Identidad:</label><input class="center" type="number" maxlength="12" required="required" v-model="form.code"/>'+
                    '<label>Ap. Paterno:</label><input v-model="form.apPaterno" required="required"/>'+
                    '<label>Ap. Materno:</label><input v-model="form.apMaterno" required="required"/>'+
                    '<label>Nombres:</label><input v-model="form.names" required="required"/>'+
                    '<label>Sexo:</label>'+
                    '<v-radio-group required="true" v-model="form.sex">'+
                        '<v-radio label="Maculino" value="M" />'+
                        '<v-radio label="Femenino" value="F" />'+
                    '</v-radio-group>'+
                '</div>'+
                '<div v-show="form==null" class="v-list">'+
                '<div v-on:click="select(item,i)" v-for="(item,i) in result.data" v-bind:class="{\'x-selected\': selected==i }" >{{item.code}}: {{item.fullName}}</div>'+
                '{{result.length}}<div v-if="result.length==0" class="yellow" >No hay resultados</div></div>'+
            '</div>'
});