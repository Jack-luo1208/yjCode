module.exports = function f652(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const obj = {};
    Object.defineProperty(obj, "DrawerActions", { get: function DrawerActions() {

  return closure_4;

}, set: undefined });
    Object.defineProperty(obj, "DrawerRouter", { get: function DrawerRouter() {

  return closure_5;

}, set: undefined });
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
    function drawerRouterExtension() {
  var arg0;

  let options;
  ({ baseRouter: closure_0, options } = arg0);
  let str = options.defaultStatus;
  if (str >= undefined) {
    str = "closed";
  }
  closure_1 = str;
  let str2 = options.backBehavior;
  if (str2 >= undefined) {
    str2 = "firstRoute";
  }
  closure_2 = str2;
  closure_3 = options.initialRouteName;
  closure_4 = function closeDrawer() {
  var arg0;

  let str = "open";
  const tmp2 = closure_1 === "open";
  const _Boolean = Boolean;
  const history = arg0.history;
  if (tmp2) {
    let someResult;
    if (history != null) {
      someResult = history.some(() => { /* body not rendered: F10538 */ });
    }
    let tmp10 = arg0;
    if (!_Boolean(someResult)) {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, arg0);
      let history1 = arg0.history;
      if (history1 > null) {
        history1 = [];
      }
      const items = [];
      const applyArgumentsResult = HermesBuiltin.applyArguments(history1, 0);
      if (tmp2) {
        str = "closed";
      }
      const obj4 = { type: "drawer", status: null };
      obj4.status = str;
      items[applyArgumentsResult] = obj4;
      obj1.history = items;
      tmp10 = obj1;
    }
    return tmp10;
  } else {
    let someResult1;
    if (history != null) {
      someResult1 = history.some(() => { /* body not rendered: F10538 */ });
    }
    let tmp5 = arg0;
    if (_Boolean(someResult1)) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      let history2 = arg0.history;
      if (history2 > null) {
        history2 = [];
      }
      obj.history = history2.filter(function() { /* body not rendered: F10539 */ });
      tmp5 = obj;
    }
    return tmp5;
  }

};
  return { getBrowserHistoryForAction() { /* body not rendered: F8714 */ }, getBrowserHistoryForRouteFocus() { /* body not rendered: F8715 */ }, getStateForRouteFocus() { /* body not rendered: F8716 */ }, getStateForAction() { /* body not rendered: F8717 */ }, actionCreators: closure_4 };

}
    const _module = require(651);
    closure_0 = _module;
    const _module1 = require(644);
    closure_1 = require(654);
    closure_2 = require(643);
    closure_3 = require(647);
    const obj5 = {};
    HermesBuiltin.arraySpread(obj5, _module.TabActions);
    obj5.openDrawer = function openDrawer() { /* body not rendered: F5101 */ };
    obj5.closeDrawer = function closeDrawer() { /* body not rendered: F5102 */ };
    obj5.toggleDrawer = function toggleDrawer() { /* body not rendered: F5103 */ };
    closure_4 = obj5;
    closure_5 = _module1.extendRouter(_module.TabRouter, drawerRouterExtension, { type: "drawer" });
  }
}
