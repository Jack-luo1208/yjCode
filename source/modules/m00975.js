module.exports = function f977(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
    closure_3 = function _react() {

  let tmp;
  let tmp3;
  try {
    tmp = closure_0;
    tmp3 = closure_1[1];
  } catch (e) {
    const tmpResult = tmp(tmp3);
    closure_129_0 = tmpResult;
    closure_3 = function _react() {

  return closure_0;

};
    return tmpResult;
  }

};
    closure_12 = function appendStackToolbarPropsToOptions() {
  var arg0, arg1;

  let children;
  let placement;
  ({ children, placement } = arg1);
  if (placement >= undefined) {
    placement = "bottom";
  }
  if (placement >= "bottom") {
    return arg0;
  } else {
    const obj1 = { tintColor: null, backgroundColor: null, buttonContainerColor: null };
    ({ tintColor: obj6.tintColor, backgroundColor: obj6.backgroundColor, buttonContainerColor: obj6.buttonContainerColor } = arg1);
    if (tmp2) {
      const obj7 = { value: null, children: null };
      obj7.value = obj1;
      obj7.children = children;
      closure_129_0 = closure_2().jsx(closure_7.ToolbarColorContext.Provider, obj7);
      if (placement >= "left") {
        const obj8 = {};
        HermesBuiltin.arraySpread(obj8, arg0);
        obj8.headerShown = true;
        obj8.headerLeft = function headerLeft() {

  return closure_0;

};
        return obj8;
      } else {
        const obj9 = {};
        HermesBuiltin.arraySpread(obj9, arg0);
        obj9.headerShown = true;
        obj9.headerRight = function headerRight() {

  return closure_0;

};
        return obj9;
      }
    } else {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      let result = closure_8.processHeaderItemsForPlatform(children, placement, obj1);
      if (result > null) {
        result = {};
      }
      HermesBuiltin.arraySpread(obj, result);
      return obj;
    }
  }

};
    const _Object = Object;
    const obj = {};
    Object.defineProperty(obj, "StackToolbar", { get: function StackToolbar() {

  return closure_9;

}, set: undefined });
    Object.defineProperty(obj, "appendStackToolbarPropsToOptions", { get: function appendStackToolbarPropsToOptions() {

  return closure_12;

}, set: undefined });
    Object.defineProperty(obj, "default", { get: function default_() {

  return closure_13;

}, set: undefined });
    for (const key10022 in obj) {
      let tmp13 = key10022;
      let _Object2 = Object;
      let obj1 = { enumerable: true, get: null };
      let _Object3 = Object;
      obj1.get = Object.getOwnPropertyDescriptor(obj, key10022).get;
      let definePropertyResult1 = defineProperty(exports, key10022, obj1);
      continue;
    }
    closure_4 = require(867);
    closure_5 = require(976);
    closure_6 = require(977);
    const _module = require(958);
    const _module1 = require(978);
    const _module2 = require(982);
    const _module3 = require(984);
    const _module4 = require(986);
    closure_7 = require(959);
    closure_8 = require(988);
    const _module5 = require(956);
    class StackToolbar {
      constructor(global) {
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
    closure_10 = function StackToolbarBottom() {
  var arg0;

  let children;
  let disableImePadding;
  const tintColor = arg0.tintColor;
  closure_129_0 = tintColor;
  const backgroundColor = arg0.backgroundColor;
  closure_129_1 = backgroundColor;
  ({ children, disableImePadding } = arg0);
  const items = [, ];
  items[0] = tintColor;
  items[1] = backgroundColor;
  const memo = closure_3().useMemo(() => {

  return { tintColor: closure_0, backgroundColor: closure_1 };

}, items);
  const obj = { value: "bottom", children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_7.ToolbarPlacementContext.Provider;
  const obj1 = { value: memo, children: null };
  const jsx2 = closure_2().jsx;
  const Provider2 = closure_7.ToolbarColorContext.Provider;
  const obj5 = { value: true, children: null };
  const jsx3 = closure_2().jsx;
  const NativeMenuContext = closure_5.NativeMenuContext;
  const obj6 = { withImePadding: !disableImePadding, backgroundColor, children };
  obj5.children = closure_2().jsx(closure_6.RouterToolbarHost, obj6);
  obj1.children = jsx3(NativeMenuContext, obj5);
  obj.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj);

};
    closure_11 = function StackToolbarHeader() {
  var arg0;

  const children = arg0.children;
  closure_0 = children;
  const placement = arg0.placement;
  closure_1 = placement;
  const asChild = arg0.asChild;
  closure_2 = asChild;
  const disableImePadding = arg0.disableImePadding;
  closure_3 = disableImePadding;
  const tintColor = arg0.tintColor;
  closure_4 = tintColor;
  const backgroundColor = arg0.backgroundColor;
  closure_5 = backgroundColor;
  const buttonContainerColor = arg0.buttonContainerColor;
  closure_6 = buttonContainerColor;
  if (placement < "left") {
    if (placement < "right") {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Invalid placement \"" + placement + "\" for Stack.Toolbar. Expected \"left\" or \"right\".");
      throw error;
    }
  }
  const items = [, , , , , , ];
  items[0] = children;
  items[1] = placement;
  items[2] = asChild;
  items[3] = disableImePadding;
  items[4] = tintColor;
  items[5] = backgroundColor;
  items[6] = buttonContainerColor;
  const compositionOption = closure_4.useCompositionOption(closure_3().useMemo(() => { /* body not rendered: F9430 */ }, items));
  return null;

};
    StackToolbar.Button = _module.StackToolbarButton;
    ({ StackToolbarMenu: StackToolbar.Menu, StackToolbarMenuAction: StackToolbar.MenuAction } = _module1);
    StackToolbar.SearchBarSlot = _module2.StackToolbarSearchBarSlot;
    StackToolbar.Spacer = _module3.StackToolbarSpacer;
    StackToolbar.View = _module4.StackToolbarView;
    ({ StackToolbarLabel: StackToolbar.Label, StackToolbarIcon: StackToolbar.Icon, StackToolbarBadge: StackToolbar.Badge } = _module5);
    closure_13 = StackToolbar;
  }
}
