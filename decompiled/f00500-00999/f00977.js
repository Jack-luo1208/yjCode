function f977(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _jsxruntime() { /* body not rendered: F6598 */ };
    closure_3 = function _react() { /* body not rendered: F6599 */ };
    closure_12 = function appendStackToolbarPropsToOptions() { /* body not rendered: F6600 */ };
    const _Object = Object;
    const obj = {};
    Object.defineProperty(obj, "StackToolbar", { get: function StackToolbar() { /* body not rendered: F6601 */ }, set: undefined });
    Object.defineProperty(obj, "appendStackToolbarPropsToOptions", { get: function appendStackToolbarPropsToOptions() { /* body not rendered: F6602 */ }, set: undefined });
    Object.defineProperty(obj, "default", { get: function default_() { /* body not rendered: F6603 */ }, set: undefined });
    for (const key10022 in obj) {
      let tmp13 = key10022;
      let _Object2 = Object;
      let obj1 = { enumerable: true, get: null };
      let _Object3 = Object;
      obj1.get = Object.getOwnPropertyDescriptor(obj, key10022).get;
      let definePropertyResult1 = defineProperty(exports, key10022, obj1);
      continue;
    }
    closure_4 = require(dependencyMap[2]);
    closure_5 = require(dependencyMap[3]);
    closure_6 = require(dependencyMap[4]);
    const _module = require(dependencyMap[5]);
    const _module1 = require(dependencyMap[6]);
    const _module2 = require(dependencyMap[7]);
    const _module3 = require(dependencyMap[8]);
    const _module4 = require(dependencyMap[9]);
    closure_7 = require(dependencyMap[10]);
    closure_8 = require(dependencyMap[11]);
    const _module5 = require(dependencyMap[12]);
    class StackToolbar {
      constructor(arg0) {
        if (closure_1_7.useToolbarPlacement()) {
          tmp13 = globalThis;
          _Error = Error;
          self = this;
          str2 = "Stack.Toolbar cannot be nested inside another Stack.Toolbar.";
          self2 = this;
          error = new Error("Stack.Toolbar cannot be nested inside another Stack.Toolbar.");
          tmp15 = error;
          throw error;
        } else {
          tmp2 = global;
          str = "bottom";
          if (global.placement < "bottom") {
            if (global.placement) {
              tmp3 = closure_1_3;
              tmp4 = closure_1_11;
              obj = {};
              tmp5 = obj;
              tmp6 = global;
              createElement = closure_1_3().createElement;
              arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
              obj.key = global.placement;
              return createElement(closure_1_11, obj);
            }
          }
          tmp8 = closure_1_2;
          tmp9 = closure_1_10;
          obj1 = {};
          tmp10 = obj1;
          tmp11 = global;
          jsx = closure_1_2().jsx;
          arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, global);
          return jsx(closure_1_10, obj1);
        }
      }
    }
    closure_9 = StackToolbar;
    closure_10 = function StackToolbarBottom() { /* body not rendered: F6605 */ };
    closure_11 = function StackToolbarHeader() { /* body not rendered: F6606 */ };
    StackToolbar.Button = _module.StackToolbarButton;
    ({ StackToolbarMenu: StackToolbar.Menu, StackToolbarMenuAction: StackToolbar.MenuAction } = _module1);
    StackToolbar.SearchBarSlot = _module2.StackToolbarSearchBarSlot;
    StackToolbar.Spacer = _module3.StackToolbarSpacer;
    StackToolbar.View = _module4.StackToolbarView;
    ({ StackToolbarLabel: StackToolbar.Label, StackToolbarIcon: StackToolbar.Icon, StackToolbarBadge: StackToolbar.Badge } = _module5);
    closure_13 = StackToolbar;
  }
}
