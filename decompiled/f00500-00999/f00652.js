function f652(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const obj = {};
    Object.defineProperty(obj, "DrawerActions", { get: function DrawerActions() { /* body not rendered: F5099 */ }, set: undefined });
    Object.defineProperty(obj, "DrawerRouter", { get: function DrawerRouter() { /* body not rendered: F5100 */ }, set: undefined });
    for (const key10015 in obj) {
      let tmp11 = key10015;
      let _Object2 = Object;
      let obj1 = { enumerable: true, get: null };
      let _Object3 = Object;
      let defineProperty2 = Object.defineProperty;
      obj1.get = Object.getOwnPropertyDescriptor(obj, key10015).get;
      let defineProperty2Result = defineProperty2(exports, key10015, obj1);
      continue;
    }
    function drawerRouterExtension() { /* body not rendered: F5098 */ }
    const _module = require(dependencyMap[0]);
    closure_0 = _module;
    const _module1 = require(dependencyMap[1]);
    closure_1 = require(dependencyMap[2]);
    closure_2 = require(dependencyMap[3]);
    closure_3 = require(dependencyMap[4]);
    const obj5 = {};
    HermesBuiltin.arraySpread(obj5, _module.TabActions);
    obj5.openDrawer = function openDrawer() { /* body not rendered: F5101 */ };
    obj5.closeDrawer = function closeDrawer() { /* body not rendered: F5102 */ };
    obj5.toggleDrawer = function toggleDrawer() { /* body not rendered: F5103 */ };
    closure_4 = obj5;
    closure_5 = _module1.extendRouter(_module.TabRouter, drawerRouterExtension, { type: "drawer" });
  }
}
