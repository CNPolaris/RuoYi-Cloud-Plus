-- ----------------------------
-- 初始化-智能网联管理
-- ----------------------------
USE `ry-cloud`;
-- 一级菜单
insert into sys_menu values('7', '智能网联', '0', '8', 'iot',             null, '', 1, 0, 'M', '0', '0', '', 'star',     103, 1, sysdate(), null, null, '智能网联目录');

-- 二级菜单
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(171, '船型管理', '7', '1', 'model', 'iot/model/index', 1, 0, 'C', '0', '0', 'iot:model:list', '#', 103, 1, sysdate(), null, null, '船型管理菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(172, '智能船', '7', '2', 'vehicle', 'iot/vehicle/index', 1, 0, 'C', '0', '0', 'iot:vehicle:list', '#', 103, 1, sysdate(), null, null, '智能船菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669350174722, '数据中心', '7', '4', 'brokerMsg', 'iot/brokerMsg/index', 1, 0, 'C', '0', '0', 'iot:brokerMsg:list', '#', 103, 1, sysdate(), null, null, '数据中心菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(173, 'MQTTBroker', '7', '3', 'broker', null, 1, 0, 'M', '0', '0', 'iot:broker:list', '#', 103, 1, sysdate(), null, null, 'MQTTBroker菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1952902501220171778, '历史轨迹', '7', '1', 'vehicleLocation', 'iot/vehicleLocation/index', 1, 0, 'C', '0', '0', 'iot:vehicleLocation:list', '#', 103, 1, sysdate(), null, null, '历史轨迹菜单');

-- 三级菜单

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1711, '船型查询', 171, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1712, '船型新增', 171, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1713, '船型修改', 171, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1714, '船型删除', 171, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1715, '船型导出', 171, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1721, '智能船查询', 172, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1722, '智能船新增', 172, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1723, '智能船修改', 172, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1724, '智能船删除', 172, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1725, '智能船导出', 172, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369026, '数据中心查询', 1951908669350174722, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369027, '数据中心新增', 1951908669350174722, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369028, '数据中心修改', 1951908669350174722, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369029, '数据中心删除', 1951908669350174722, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369030, '数据中心导出', 1951908669350174722, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1731, 'MQTTBroker查询', 173, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1732, 'MQTTBroker新增', 173, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1733, 'MQTTBroker修改', 173, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1734, 'MQTTBroker删除', 173, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1735, 'MQTTBroker导出', 173, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294593, 'Broker日志', '173', '1', 'brokerLog', 'iot/brokerLog/index', 1, 0, 'C', '0', '0', 'iot:brokerLog:list', '#', 103, 1, sysdate(), null, null, 'Broker日志菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294594, 'Broker日志查询', 1949299436317294593, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294595, 'Broker日志新增', 1949299436317294593, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294596, 'Broker日志修改', 1949299436317294593, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294597, 'Broker日志删除', 1949299436317294593, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294598, 'Broker日志导出', 1949299436317294593, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1952902501220171779, '历史轨迹查询', 1952902501220171778, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicleLocation:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1952902501220171780, '历史轨迹新增', 1952902501220171778, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicleLocation:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1952902501220171781, '历史轨迹修改', 1952902501220171778, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicleLocation:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1952902501220171782, '历史轨迹删除', 1952902501220171778, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicleLocation:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1952902501220171783, '历史轨迹导出', 1952902501220171778, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicleLocation:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu values('8', '软件制品管理', '0', '8', 'artifacts',       null, '', 1, 0, 'M', '0', '0', '', 'star',     103, 1, sysdate(), null, null, '软件产品目录');

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060524875778, '软件产品', '8', '0', 'products', 'artifacts/products/index', 1, 0, 'C', '0', '0', 'iot:products:list', '#', 103, 1, sysdate(), null, null, '软件产品菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060524875779, '软件产品查询', 1957705060524875778, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:products:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060524875780, '软件产品新增', 1957705060524875778, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:products:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060524875781, '软件产品修改', 1957705060524875778, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:products:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060524875782, '软件产品删除', 1957705060524875778, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:products:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060524875783, '软件产品导出', 1957705060524875778, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:products:export',       '#', 103, 1, sysdate(), null, null, '');

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705059765706753, '软件软件版本', '8', '1', 'versions', 'artifacts/versions/index', 1, 0, 'C', '0', '0', 'iot:versions:list', '#', 103, 1, sysdate(), null, null, '软件软件版本菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705059765706754, '软件软件版本查询', 1957705059765706753, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:versions:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705059765706755, '软件软件版本新增', 1957705059765706753, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:versions:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705059765706756, '软件软件版本修改', 1957705059765706753, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:versions:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705059765706757, '软件软件版本删除', 1957705059765706753, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:versions:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705059765706758, '软件软件版本导出', 1957705059765706753, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:versions:export',       '#', 103, 1, sysdate(), null, null, '');

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060189331458, '下载记录', '8', '1', 'records', 'artifacts/records/index', 1, 0, 'C', '0', '0', 'iot:records:list', '#', 103, 1, sysdate(), null, null, '下载记录菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060189331459, '下载记录查询', 1957705060189331458, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:records:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060189331460, '下载记录新增', 1957705060189331458, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:records:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060189331461, '下载记录修改', 1957705060189331458, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:records:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060189331462, '下载记录删除', 1957705060189331458, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:records:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1957705060189331463, '下载记录导出', 1957705060189331458, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:records:export',       '#', 103, 1, sysdate(), null, null, '');
