
















































<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="ISBN号" prop="bianhao">
				<el-input v-model="ruleForm.bianhao" 
					placeholder="ISBN号" clearable :readonly="ro.bianhao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="教材名称" prop="jiaocaimingcheng">
				<el-input v-model="ruleForm.jiaocaimingcheng" 
					placeholder="教材名称" clearable :readonly="ro.jiaocaimingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="教材分类" prop="jiaocaifenlei">
				<el-select v-model="ruleForm.jiaocaifenlei" placeholder="请选择教材分类" :disabled="ro.jiaocaifenlei"  filterable>
					<el-option
						v-for="(item,index) in jiaocaifenleiOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="教材图片" v-if="type!='cross' || (type=='cross' && !ro.jiaocaitupian)" prop="jiaocaitupian">
				<file-upload
					tip="点击上传教材图片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.jiaocaitupian"
					:fileUrls="ruleForm.jiaocaitupian?ruleForm.jiaocaitupian:''"
					@change="jiaocaitupianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="教材图片" prop="jiaocaitupian">
				<img v-if="ruleForm.jiaocaitupian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.jiaocaitupian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.jiaocaitupian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="课程名称" prop="kechengmingcheng">
				<el-select  @change="kechengmingchengChange" v-model="ruleForm.kechengmingcheng" placeholder="请选择课程名称" :disabled="ro.kechengmingcheng" filterable>
					<el-option
						v-for="(item,index) in kechengmingchengOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="所属专业" prop="suoshuzhuanye">
				<el-input v-model="ruleForm.suoshuzhuanye" 
					placeholder="所属专业" clearable :readonly="ro.suoshuzhuanye"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="适用年级" prop="shiyongnianji">
				<el-input v-model="ruleForm.shiyongnianji" 
					placeholder="适用年级" clearable :readonly="ro.shiyongnianji"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="作者" prop="zuozhe">
				<el-input v-model="ruleForm.zuozhe" 
					placeholder="作者" clearable :readonly="ro.zuozhe"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="版本" prop="banben">
				<el-input v-model="ruleForm.banben" 
					placeholder="版本" clearable :readonly="ro.banben"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="成色" prop="chengse">
				<el-select v-model="ruleForm.chengse" placeholder="请选择成色" :disabled="ro.chengse"  filterable>
					<el-option
						v-for="(item,index) in chengseOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="价格" prop="jiage">
				<el-input-number v-model="ruleForm.jiage" placeholder="价格" :disabled="ro.jiage"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="数量" prop="shuliang">
				<el-input v-model.number="ruleForm.shuliang" 
					placeholder="数量" clearable :readonly="ro.shuliang"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="发布时间" prop="fabushijian">
				<el-date-picker
					:disabled="ro.fabushijian"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.fabushijian" 
					type="date"
					placeholder="发布时间">
				</el-date-picker> 
			</el-form-item>
			<el-form-item class="add-item" label="学生学号" prop="xueshengxuehao">
				<el-input v-model="ruleForm.xueshengxuehao" 
					placeholder="学生学号" clearable :readonly="ro.xueshengxuehao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="学生姓名" prop="xueshengxingming">
				<el-input v-model="ruleForm.xueshengxingming" 
					placeholder="学生姓名" clearable :readonly="ro.xueshengxingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="教材详情" prop="jiaocaixiangqing">
				<editor 
					v-model="ruleForm.jiaocaixiangqing" 
					class="editor" 
					myQuillEditor="jiaocaixiangqing"
					action="file/upload">
				</editor>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit(null)">
					<span class="icon iconfont icon-xiugai17"></span>
					<span class="text">提交信息</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu8"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					bianhao : false,
					jiaocaimingcheng : false,
					jiaocaifenlei : false,
					jiaocaitupian : false,
					kechengmingcheng : false,
					suoshuzhuanye : false,
					shiyongnianji : false,
					zuozhe : false,
					banben : false,
					chengse : false,
					jiage : false,
					shuliang : false,
					jiaocaixiangqing : false,
					fabushijian : false,
					xueshengxuehao : false,
					xueshengxingming : false,
					sfsh : false,
					shhf : false,
					thumbsupnum : false,
					crazilynum : false,
					clicktime : false,
					clicknum : false,
					discussnum : false,
					storeupnum : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					bianhao: '',
					jiaocaimingcheng: '',
					jiaocaifenlei: '',
					jiaocaitupian: '',
					kechengmingcheng: '',
					suoshuzhuanye: '',
					shiyongnianji: '',
					zuozhe: '',
					banben: '',
					chengse: '',
					jiage: '',
					shuliang: '',
					jiaocaixiangqing: '',
					fabushijian: '',
					xueshengxuehao: '',
					xueshengxingming: '',
					thumbsupnum: '',
					crazilynum: '',
					clicktime: '',
					clicknum: '',
					discussnum: '',
					storeupnum: '',
				},
				jiaocaifenleiOptions: [],
				kechengmingchengOptions: [],
				chengseOptions: [],

				rules: {
					bianhao: [
					],
					jiaocaimingcheng: [
						{ required: true, message: '教材名称不能为空', trigger: 'blur' },
					],
					jiaocaifenlei: [
						{ required: true, message: '教材分类不能为空', trigger: 'blur' },
					],
					jiaocaitupian: [
					],
					kechengmingcheng: [
					],
					suoshuzhuanye: [
					],
					shiyongnianji: [
					],
					zuozhe: [
					],
					banben: [
					],
					chengse: [
					],
					jiage: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					shuliang: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					jiaocaixiangqing: [
					],
					fabushijian: [
					],
					xueshengxuehao: [
					],
					xueshengxingming: [
					],
					sfsh: [
					],
					shhf: [
					],
					thumbsupnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					crazilynum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					clicktime: [
					],
					clicknum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					discussnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					storeupnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
			},



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
			this.ruleForm.fabushijian = this.getCurDate()
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file ){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='bianhao'){
							this.ruleForm.bianhao = obj[o];
							this.ro.bianhao = true;
							continue;
						}
						if(o=='jiaocaimingcheng'){
							this.ruleForm.jiaocaimingcheng = obj[o];
							this.ro.jiaocaimingcheng = true;
							continue;
						}
						if(o=='jiaocaifenlei'){
							this.ruleForm.jiaocaifenlei = obj[o];
							this.ro.jiaocaifenlei = true;
							continue;
						}
						if(o=='jiaocaitupian'){
							this.ruleForm.jiaocaitupian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.jiaocaitupian = true;
							continue;
						}
						if(o=='kechengmingcheng'){
							this.ruleForm.kechengmingcheng = obj[o];
							this.ro.kechengmingcheng = true;
							continue;
						}
						if(o=='suoshuzhuanye'){
							this.ruleForm.suoshuzhuanye = obj[o];
							this.ro.suoshuzhuanye = true;
							continue;
						}
						if(o=='shiyongnianji'){
							this.ruleForm.shiyongnianji = obj[o];
							this.ro.shiyongnianji = true;
							continue;
						}
						if(o=='zuozhe'){
							this.ruleForm.zuozhe = obj[o];
							this.ro.zuozhe = true;
							continue;
						}
						if(o=='banben'){
							this.ruleForm.banben = obj[o];
							this.ro.banben = true;
							continue;
						}
						if(o=='chengse'){
							this.ruleForm.chengse = obj[o];
							this.ro.chengse = true;
							continue;
						}
						if(o=='jiage'){
							this.ruleForm.jiage = obj[o];
							this.ro.jiage = true;
							continue;
						}
						if(o=='shuliang'){
							this.ruleForm.shuliang = obj[o];
							this.ro.shuliang = true;
							continue;
						}
						if(o=='jiaocaixiangqing'){
							this.ruleForm.jiaocaixiangqing = obj[o];
							this.ro.jiaocaixiangqing = true;
							continue;
						}
						if(o=='fabushijian'){
							this.ruleForm.fabushijian = obj[o];
							this.ro.fabushijian = true;
							continue;
						}
						if(o=='xueshengxuehao'){
							this.ruleForm.xueshengxuehao = obj[o];
							this.ro.xueshengxuehao = true;
							continue;
						}
						if(o=='xueshengxingming'){
							this.ruleForm.xueshengxingming = obj[o];
							this.ro.xueshengxingming = true;
							continue;
						}
						if(o=='thumbsupnum'){
							this.ruleForm.thumbsupnum = obj[o];
							this.ro.thumbsupnum = true;
							continue;
						}
						if(o=='crazilynum'){
							this.ruleForm.crazilynum = obj[o];
							this.ro.crazilynum = true;
							continue;
						}
						if(o=='clicktime'){
							this.ruleForm.clicktime = obj[o];
							this.ro.clicktime = true;
							continue;
						}
						if(o=='clicknum'){
							this.ruleForm.clicknum = obj[o];
							this.ro.clicknum = true;
							continue;
						}
						if(o=='discussnum'){
							this.ruleForm.discussnum = obj[o];
							this.ro.discussnum = true;
							continue;
						}
						if(o=='storeupnum'){
							this.ruleForm.storeupnum = obj[o];
							this.ro.storeupnum = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if((json.xueshengxuehao!=''&&json.xueshengxuehao) || json.xueshengxuehao==0){
							this.ruleForm.xueshengxuehao = json.xueshengxuehao;
							this.ro.xueshengxuehao = true;
						}
						if((json.xueshengxingming!=''&&json.xueshengxingming) || json.xueshengxingming==0){
							this.ruleForm.xueshengxingming = json.xueshengxingming;
							this.ro.xueshengxingming = true;
						}
					}
				});
				this.$http.get('option/jiaocaifenlei/jiaocaifenlei', {}).then(res => {
					if (res.data.code == 0) {
						this.jiaocaifenleiOptions = res.data.data;
					}
				});
				this.$http.get('option/kechengxinxi/kechengmingcheng', {}).then(res => {
					if (res.data.code == 0) {
						this.kechengmingchengOptions = res.data.data;
					}
				});
				this.chengseOptions = "全新,9成新,8成新,7成新,6成新,5成新,4成新,3成新".split(',')

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit(null)
					}, 300)
				}
			},
			// 下二随
			kechengmingchengChange () {
				this.$http.get('follow/kechengxinxi/kechengmingcheng?columnValue=' + this.ruleForm.kechengmingcheng, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						if(res.data.data.suoshuzhuanye){
							this.ruleForm.suoshuzhuanye = res.data.data.suoshuzhuanye
						}
						if(res.data.data.shiyongnianji){
							this.ruleForm.shiyongnianji = res.data.data.shiyongnianji
						}
					}
				});
			},

			// 多级联动参数
			// 多级联动参数
			async info() {
				await this.$http.get(`jiaocaixinxi/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit(subMitType=null) {
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}

						await this.$http.post(`jiaocaixinxi/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								await this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			jiaocaitupianUploadChange(fileUrls) {
				this.ruleForm.jiaocaitupian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 20px 10% 40px;
		margin: 10px auto;
		background: none;
		width: 100%;
		position: relative;
		.add-update-form {
			border: 0px solid #eee;
			border-radius: 10px;
			padding: 40px 10% 20px 10%;
			background: none;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				border: 1px solid #09855F;
				padding: 0;
				margin: 0 0 24px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #333;
					white-space: nowrap;
					font-weight: 500;
					width: 200px;
					font-size: 16px;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 200px;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 0 solid #000;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 0 solid #000;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: 100%;
				}
				.el-select /deep/ .el-input__inner {
					border: 0 solid #000;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 0 solid #000;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload__tip {
					color: #666;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 0 solid #000;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #123;
					font-size: 16px;
				}
				/deep/ textarea::placeholder {
					color: #123;
					font-size: 16px;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.editor /deep/.ql-toolbar {
					border: 1px solid #eee;
					background: none;
					border-width: 1px 1px 0;
				}
				.editor /deep/.ql-container {
					border: 1px solid #eee;
					background: none;
					min-height: 180px;
				}
				.editor /deep/.ql-container .ql-blank::before {
					color: #999;
				}
				.upload-img {
					object-fit: cover;
					width: 120px;
					height: 120px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #09855F;
					width: auto;
					height: 34px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #666;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #ddd;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					opacity: 0.8;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px auto;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 1px solid #09855F;
					cursor: pointer;
					border-radius: 20px;
					padding: 0 15px;
					margin: 0 20px 0 0;
					outline: none;
					background: #09855F;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
						font-size: 16px;
					}
				}
				.submitBtn:hover {
					opacity: 0.7;
					.icon {
						color: #000;
					}
					.text {
						color: #000;
					}
				}
				.closeBtn {
					border: 1px solid #000;
					cursor: pointer;
					border-radius: 20px;
					padding: 0 15px;
					margin: 0 20px 0 0;
					outline: none;
					background: none;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: #000;
						font-size: 18px;
					}
					.text {
						color: #000;
						font-size: 16px;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
					}
					.text {
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
