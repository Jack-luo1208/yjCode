module.exports = function f980(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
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
  closure_10 = function convertStackToolbarMenuPropsToRNHeaderItem() {
  var arg0;

  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  if (!arg0.hidden) {
    const result = closure_6.warnIfHeaderItemHasImage("Stack.Toolbar.Menu", arg0.image);
    let str2 = arg0.title;
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ title: 0 }));
    const Children = closure_3().Children;
    const toArrayResult = Children.toArray(arg0.children);
    const found = toArrayResult.filter(() => {
  var arg0;

  let isChildOfTypeResult = closure_4.isChildOfType(arg0, closure_12);
  const obj = closure_4;
  if (!isChildOfTypeResult) {
    isChildOfTypeResult = obj.isChildOfType(arg0, closure_9);
  }
  return isChildOfTypeResult;

});
    const firstChildOfType = closure_4.getFirstChildOfType(arg0.children, closure_7.StackToolbarLabel);
    let str3;
    const obj = closure_6;
    if (firstChildOfType != null) {
      str3 = firstChildOfType.props.children;
    }
    if (str3 > null) {
      str3 = str2;
    }
    if (str3 > null) {
      str3 = "";
    }
    if (str2 > null) {
      str2 = "";
    }
    const obj5 = {};
    HermesBuiltin.arraySpread(obj5, obj.convertStackHeaderSharedPropsToRNSharedHeaderItem(arraySpreadResult, flag));
    obj5.label = str3;
    obj5.type = "menu";
    const obj6 = { multiselectable: true, items: null };
    const mapped = found.map(() => {
  var arg0;

  let children;
  let icon;
  let unstable_keepPresented;
  if (closure_4.isChildOfType(arg0, closure_9)) {
    return closure_11(arg0.props);
  } else {
    const props = arg0.props;
    const result = closure_6.warnIfHeaderItemHasImage("Stack.Toolbar.MenuAction", props.image);
    ({ children, unstable_keepPresented, icon } = props);
    const isOn = props.isOn;
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, props, Object.assign({ children: 0, isOn: 0, unstable_keepPresented: 0, icon: 0 }));
    const result1 = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(props);
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.description = props.subtitle;
    obj1.type = "action";
    obj1.label = result1.label;
    let str3 = "off";
    if (isOn) {
      str3 = "on";
    }
    obj1.state = str3;
    let fn = props.onPress;
    if (fn > null) {
      fn = function() { /* body not rendered: F9446 */ };
    }
    obj1.onPress = fn;
    if (unstable_keepPresented < undefined) {
      obj1.keepsMenuPresented = unstable_keepPresented;
    }
    if (result1.icon) {
      obj1.icon = result1.icon;
    }
    return obj1;
  }

});
    obj6.items = mapped.filter(function() { /* body not rendered: F9442 */ });
    obj5.menu = obj6;
    if (str2) {
      obj5.menu.title = str2;
    }
    return obj5;
  }

};
  closure_11 = function convertStackToolbarSubmenuMenuPropsToRNHeaderItem() {
  var arg0;

  if (!arg0.hidden) {
    const result = closure_6.warnIfHeaderItemHasImage("Stack.Toolbar.Menu", arg0.image);
    const result1 = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0);
    const Children = closure_3().Children;
    const toArrayResult = Children.toArray(arg0.children);
    const found = toArrayResult.filter(() => {
  var arg0;

  let isChildOfTypeResult = closure_4.isChildOfType(arg0, closure_12);
  const obj = closure_4;
  if (!isChildOfTypeResult) {
    isChildOfTypeResult = obj.isChildOfType(arg0, closure_9);
  }
  return isChildOfTypeResult;

});
    const obj = { type: "submenu", items: null, label: null, multiselectable: true };
    const mapped = found.map(() => {
  var arg0;

  let children;
  let icon;
  let unstable_keepPresented;
  if (closure_4.isChildOfType(arg0, closure_9)) {
    return closure_11(arg0.props);
  } else {
    const props = arg0.props;
    const result = closure_6.warnIfHeaderItemHasImage("Stack.Toolbar.MenuAction", props.image);
    ({ children, unstable_keepPresented, icon } = props);
    const isOn = props.isOn;
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, props, Object.assign({ children: 0, isOn: 0, unstable_keepPresented: 0, icon: 0 }));
    const result1 = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(props);
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.description = props.subtitle;
    obj1.type = "action";
    obj1.label = result1.label;
    let str3 = "off";
    if (isOn) {
      str3 = "on";
    }
    obj1.state = str3;
    let fn = props.onPress;
    if (fn > null) {
      fn = function() { /* body not rendered: F9446 */ };
    }
    obj1.onPress = fn;
    if (unstable_keepPresented < undefined) {
      obj1.keepsMenuPresented = unstable_keepPresented;
    }
    if (result1.icon) {
      obj1.icon = result1.icon;
    }
    return obj1;
  }

});
    obj.items = mapped.filter(() => { /* body not rendered: F9445 */ });
    obj.label = result1.label || arg0.title || "";
    if (arg0.inline < undefined) {
      obj.inline = arg0.inline;
    }
    if (arg0.palette < undefined) {
      let str2 = "default";
      if (arg0.palette) {
        str2 = "palette";
      }
      obj.layout = str2;
    }
    if (arg0.destructive < undefined) {
      obj.destructive = arg0.destructive;
    }
    if (result1.icon) {
      obj.icon = result1.icon;
    }
    return obj;
  }

};
  closure_13 = function convertStackToolbarMenuActionPropsToRNHeaderItem() {
  var arg0;

  let children;
  let icon;
  let unstable_keepPresented;
  const result = closure_6.warnIfHeaderItemHasImage("Stack.Toolbar.MenuAction", arg0.image);
  ({ children, unstable_keepPresented, icon } = arg0);
  const isOn = arg0.isOn;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, isOn: 0, unstable_keepPresented: 0, icon: 0 }));
  const result1 = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0);
  const obj = {};
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.description = arg0.subtitle;
  obj.type = "action";
  obj.label = result1.label;
  let str = "off";
  if (isOn) {
    str = "on";
  }
  obj.state = str;
  let fn = arg0.onPress;
  if (fn > null) {
    fn = function() { /* body not rendered: F9446 */ };
  }
  obj.onPress = fn;
  if (unstable_keepPresented < undefined) {
    obj.keepsMenuPresented = unstable_keepPresented;
  }
  if (result1.icon) {
    obj.icon = result1.icon;
  }
  return obj;

};
  const obj = {};
  Object.defineProperty(obj, "StackToolbarMenu", { get: function StackToolbarMenu() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "StackToolbarMenuAction", { get: function StackToolbarMenuAction() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "convertStackToolbarMenuActionPropsToRNHeaderItem", { get: function convertStackToolbarMenuActionPropsToRNHeaderItem() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "convertStackToolbarMenuPropsToRNHeaderItem", { get: function convertStackToolbarMenuPropsToRNHeaderItem() {

  return closure_10;

}, set: undefined });
  for (const key10026 in obj) {
    let tmp4 = key10026;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10026).get;
    let definePropertyResult1 = defineProperty(exports, key10026, obj1);
    continue;
  }
  closure_4 = require(883);
  closure_5 = require(959);
  closure_6 = require(960);
  const _module = require(956);
  closure_7 = _module;
  const _module1 = require(979);
  closure_8 = _module1;
  class StackToolbarMenu {
    constructor(global) {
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
    constructor(global) {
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
