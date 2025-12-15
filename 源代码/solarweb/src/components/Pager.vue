<template>
    <el-pagination
        background
        :current-page="pageIndex"
        :page-size="pageSize"
        :pager-count="11"
        layout="prev, pager, next"
        :total="totalItemCount"
        @size-change="changePageSize"
        @current-change="changePageIndex">
    </el-pagination>
</template>
<script>
export default {
    props:{
        pageIndex:{
            type:Number,
            default:1
        },
        pageSize:{
            type:Number,
            default:10
        },
        totalItemCount:{
            type:Number,
            default:0
        }
    },
    data(){
        return{

        }
    },
    methods:{
        changePageIndex(index){
            this.$emit('update:pageIndex', index);
            this.changePage(index,this.pageSize);
        },
        changePageSize(size){
            this.$emit('update:pageSize', size);
            this.$emit('update:pageIndex', 1);
            this.changePage(1,size);
        },
        changePage(index,size){
            this.$emit("change",index,size)
        },

    }
}
</script>
<style scoped>
.el-pagination{
  display: flex;
  justify-content: center;
  margin-top: 15px;
}
</style>
