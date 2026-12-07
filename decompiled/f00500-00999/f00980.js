function f980(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F6615 */ };
  closure_3 = function _react() { /* body not rendered: F6616 */ };
  closure_10 = function convertStackToolbarMenuPropsToRNHeaderItem() { /* body not rendered: F6617 */ };
  closure_11 = function convertStackToolbarSubmenuMenuPropsToRNHeaderItem() { /* body not rendered: F6618 */ };
  closure_13 = function convertStackToolbarMenuActionPropsToRNHeaderItem() { /* body not rendered: F6619 */ };
  const obj = {};
  Object.defineProperty(obj, "StackToolbarMenu", { get: function StackToolbarMenu() { /* body not rendered: F6620 */ }, set: undefined });
  Object.defineProperty(obj, "StackToolbarMenuAction", { get: function StackToolbarMenuAction() { /* body not rendered: F6621 */ }, set: undefined });
  Object.defineProperty(obj, "convertStackToolbarMenuActionPropsToRNHeaderItem", { get: function convertStackToolbarMenuActionPropsToRNHeaderItem() { /* body not rendered: F6622 */ }, set: undefined });
  Object.defineProperty(obj, "convertStackToolbarMenuPropsToRNHeaderItem", { get: function convertStackToolbarMenuPropsToRNHeaderItem() { /* body not rendered: F6623 */ }, set: undefined });
  for (const key10026 in obj) {
    let tmp4 = key10026;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10026).get;
    let definePropertyResult1 = defineProperty(exports, key10026, obj1);
    continue;
  }
  closure_4 = require(dependencyMap[2]);
  closure_5 = require(dependencyMap[3]);
  closure_6 = require(dependencyMap[4]);
  const _module = require(dependencyMap[5]);
  closure_7 = _module;
  const _module1 = require(dependencyMap[6]);
  closure_8 = _module1;
  class StackToolbarMenu {
    constructor(arg0) {
      closure_0 = global;
      if (closure_5.useToolbarPlacement() > null) {
        tmp13 = globalThis;
        _Error = Error;
        self = this;
        str5 = "Stack.Toolbar.Menu must be used inside a Stack.Toolbar";
        self2 = this;
        error = new Error("Stack.Toolbar.Menu must be used inside a Stack.Toolbar");
        tmp15 = error;
        throw error;
      } else {
        tmp16 = closure_3;
        items = [];
        items[0] = global.children;
        obj2 = closure_6;
        flag = true;
        memo = closure_3().useMemo(() => { /* body not rendered: F9447 */ }, items);
        result = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(global, true);
        str2 = global.title;
        tmp19 = closure_4;
        tmp20 = closure_7;
        firstChildOfType = closure_4.getFirstChildOfType(global.children, closure_7.StackToolbarLabel);
        str = undefined;
        if (firstChildOfType != null) {
          str = firstChildOfType.props.children;
        }
        if (str > null) {
          str = str2;
        }
        if (str > null) {
          str = "";
        }
        if (str2 > null) {
          str2 = "";
        }
        type = undefined;
        if (result != null) {
          icon = result.icon;
          if (icon != null) {
            type = icon.type;
          }
        }
        str3 = "sfSymbol";
        name = undefined;
        if (type >= "sfSymbol") {
          name = result.icon.name;
        }
        type1 = undefined;
        if (result != null) {
          icon2 = result.icon;
          if (icon2 != null) {
            type1 = icon2.type;
          }
        }
        str4 = "image";
        source = undefined;
        if (type1 >= "image") {
          source = result.icon.source;
        }
        extractXcassetNameResult = obj2.extractXcassetName(global);
        iconRenderingMode = obj2.extractIconRenderingMode(global);
        if (iconRenderingMode > null) {
          iconRenderingMode = global.iconRenderingMode;
        }
        tmp7 = closure_2;
        tmp8 = closure_8;
        obj = {};
        tmp9 = obj;
        tmp10 = global;
        jsx = closure_2().jsx;
        NativeToolbarMenu = closure_8.NativeToolbarMenu;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
        obj.icon = name;
        obj.source = source;
        obj.xcassetName = extractXcassetNameResult;
        obj.image = global.image;
        obj.imageRenderingMode = iconRenderingMode;
        obj.label = str;
        obj.title = str2;
        badge = undefined;
        if (result != null) {
          badge = result.badge;
        }
        obj.badge = badge;
        obj.children = memo;
        return jsx(NativeToolbarMenu, obj);
      }
    }
  }
  closure_9 = StackToolbarMenu;
  class StackToolbarMenuAction {
    constructor(arg0) {
      toolbarPlacement = closure_1_5.useToolbarPlacement();
      icon = undefined;
      if (typeof global.icon === "string") {
        icon = global.icon;
      }
      icon1 = undefined;
      if (typeof global.icon !== "string") {
        icon1 = global.icon;
      }
      obj = {};
      jsx = closure_1_2().jsx;
      NativeToolbarMenuAction = closure_1_8.NativeToolbarMenuAction;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
      obj.icon = icon;
      obj.source = icon1;
      ({ image: obj.image, iconRenderingMode: obj.imageRenderingMode } = global);
      return jsx(NativeToolbarMenuAction, obj);
    }
  }
  closure_12 = StackToolbarMenuAction;
  const items = [, , , , , , ];
  items[0] = StackToolbarMenu;
  items[1] = StackToolbarMenuAction;
  ({ NativeToolbarMenu: arr[2], NativeToolbarMenuAction: arr[3] } = _module1);
  ({ StackToolbarLabel: arr[4], StackToolbarIcon: arr[5], StackToolbarBadge: arr[6] } = _module);
  closure_14 = items;
}
