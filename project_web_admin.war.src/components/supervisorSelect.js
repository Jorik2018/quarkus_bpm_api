Vue.component('supervisorSelect',{
    data:function(){
        return {
            value:null
        }
    },
    methods:{
        change_employee(v){
            var me=this;
            var v2=v!=null?v.people:null;
            v2=v2?{code:v2.code,fullName:v2.fullName}:null;
            this.$emit('input',v2);
        }
    },
    template:'<div><v-autocomplete v-model="value" required="required" v-on:input="change_employee" src="/admin/rh/api/employee" label="people.fullName">'+
            '<template v-slot="{row}">'+
            '{{row.people.code}}: {{row.people.fullName}}'+
            '</template>'+
            '</v-autocomplete></div>'
});