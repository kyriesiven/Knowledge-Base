controller层：控制层，负责前后端交互，接收前端发送的请求，然后调用service层，service层再返回数据给它，它再返回给前端。

service层：业务层，负责业务逻辑的处理，调用dao层操作数据库，再对返回的数据进行各种业务上的处理，再返回给控制层。

dao层：数据持久层，也叫mapper层，主要是操作数据库，完成增删改查功能，把数据返回给service层。

model层：数据库实体层，存放实体类，实现get、set方法。属性要和数据库的一样。



### 前端结构web：

#### -public

######  	-index.html启动首页

#### -src(项目开发主文件)

######         -assets(静态资源)

######         -components(组件)

######  	-router(页面路由)

######  	-store(全局存数据)

######  	-views(页面)

######  	-APP.vue(初始页面)

######  	-main.ts(初始配置文件,集成第三方组件)

#### -.eslintrc.js(关闭校验)

#### -package.json(相当于pom.xml)

#### -package-lock.json （锁定小版本号）

##### 



### 

### 后端结构src：

#### -controller(控制层)

#### -service（服务层）

#### -mapper（Dao层）

#### -domain（ORM<对象关系映射>,数据库映射层）

######       -数据库表名

######       -数据库表Example（增删改查）

#### -req(request,请求类)

######       -参数请求类型

#### -resp(response,通用返回类)

######       -参数返回类型

#### -util(工具)

######       -CopyUtil（拷贝工具：将Example的查询结果拷贝到resp中）

##### 

##### wiki

controller->service->mapper(Dao)->domain(entity,pojo:数据库的一一映射)



##### 表：

ebook:电子书列表查询接口



C:\\ProgramData\\chocolatey



npm install ant-design-vue@2.0.0-rc.3 --save

