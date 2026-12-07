module.exports = function f981(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_21 = function getVisibleMenuEntries() {
  var arg0;

  const Children = closure_3().Children;
  const toArrayResult = Children.toArray(arg0);
  return toArrayResult.filter(() => {
  var arg0;

  let isValidElementResult = closure_3().isValidElement(arg0);
  if (isValidElementResult) {
    isValidElementResult = !closure_8.isChildOfType(arg0, closure_13.StackToolbarLabel);
  }
  if (isValidElementResult) {
    isValidElementResult = !closure_8.isChildOfType(arg0, closure_13.StackToolbarIcon);
  }
  if (isValidElementResult) {
    isValidElementResult = !closure_8.isChildOfType(arg0, closure_13.StackToolbarBadge);
  }
  if (isValidElementResult) {
    isValidElementResult = !arg0.props.hidden;
  }
  if (isValidElementResult) {
    let inline = arg0.props.inline;
    if (inline) {
      const children = arg0.props.children;
      const Children = closure_3().Children;
      const toArrayResult = Children.toArray(children);
      inline = toArrayResult.filter(() => { /* body not rendered: F9450 */ }).length === 0;
    }
    isValidElementResult = !inline;
  }
  return isValidElementResult;

});

};
  closure_22 = function groupMenuEntries() {
  var arg0;

  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  const items = [];
  let items1 = [];
  let combined = "" + str + "^";
  const tmp2 = closure_21(arg0);
  const iter = tmp2[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp19 = nextResult;
    let tmp20 = items1;
    if (nextResult.props.inline) {
      if (items1.length > 0) {
        let obj = { key: null, entries: null };
        let tmp6 = combined;
        obj.key = combined;
        let tmp7 = items1;
        obj.entries = items1;
        let arr1 = items.push(obj);
        items1 = [];
      }
      let tmp9 = nextResult;
      let _HermesInternal = HermesInternal;
      let combined1 = "" + str + tmp19.key;
      let push = items.push;
      let tmp11 = closure_22;
      let _HermesInternal2 = HermesInternal;
      let items2 = [];
      let tmp12 = items2;
      let num = 0;
      let applyArgumentsResult = HermesBuiltin.applyArguments(closure_22(tmp19.props.children, "" + combined1 + "/"), 0);
      let tmp14 = push;
      let tmp15 = items2;
      let tmp16 = items;
      let applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items2, items);
      let _HermesInternal3 = HermesInternal;
      combined = "" + combined1 + "$";
    } else {
      let tmp4 = nextResult;
      let arr4 = items1.push(tmp19);
    }
    continue;
  }
  if (items1.length > 0) {
    const obj1 = { key: null, entries: null };
    obj1.key = combined;
    obj1.entries = items1;
    items.push(obj1);
  }
  return items;

};
  closure_23 = function MenuItems() { /* body not rendered: F6630 */ };
  closure_24 = function MenuGroups() {
  var arg0;

  closure_0 = arg0.containerColor;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  const children = arg0.children;
  const requireExpoUIResult = closure_4.requireExpoUI(closure_16);
  ({ DropdownMenuGroup: closure_1, Spacer: closure_2 } = requireExpoUIResult.expoUI);
  closure_3 = requireExpoUIResult.modifiers.height;
  const arr = closure_22(children);
  closure_4 = arr;
  return arr.map(() => { /* body not rendered: F9452 */ });

};
  const obj = {};
  Object.defineProperty(obj, "NativeToolbarMenu", { get: function NativeToolbarMenu() {

  return closure_25;

}, set: undefined });
  Object.defineProperty(obj, "NativeToolbarMenuAction", { get: function NativeToolbarMenuAction() {

  return closure_26;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp2 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  closure_4 = require(963);
  closure_5 = require(885);
  closure_6 = require(964);
  closure_7 = require(806);
  closure_8 = require(883);
  closure_9 = require(965);
  closure_10 = require(959);
  closure_11 = require(966);
  closure_12 = require(974);
  closure_13 = require(956);
  closure_14 = require(980);
  closure_15 = require(981);
  closure_16 = "Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.";
  closure_17 = 2;
  closure_18 = 20;
  closure_19 = closure_3().createContext(null);
  closure_20 = closure_3().createContext(undefined);
  closure_25 = function NativeToolbarMenu() {
  var arg0;

  let Box;
  let DropdownMenuItem;
  let DropdownMenuPopup;
  let Icon;
  let IconButton;
  let Text;
  let tmp3;
  let tmp4;
  closure_129_0 = arg0;
  const requireExpoUIResult = closure_4.requireExpoUI(closure_16);
  const expoUI = requireExpoUIResult.expoUI;
  ({ Box, DropdownMenuItem, DropdownMenuPopup, Icon } = expoUI);
  const modifiers = requireExpoUIResult.modifiers;
  const verticalScroll = modifiers.verticalScroll;
  ({ IconButton, Text } = expoUI);
  const background = modifiers.background;
  const state = closure_3().useState(false);
  [tmp3, tmp4] = state;
  const useResult = closure_3().use(closure_19);
  closure_129_2 = useResult;
  let useResult1 = closure_3().use(closure_20);
  const toolbarColors = closure_10.useToolbarColors();
  let tintColor = arg0.tintColor;
  const tmp5 = closure_19;
  if (tintColor > null) {
    tintColor = toolbarColors.tintColor;
  }
  if (tintColor > null) {
    tintColor = closure_11.DEFAULT_TOOLBAR_TINT_COLOR();
  }
  let tmp9 = null;
  if (arg0.imageRenderingMode < "original") {
    tmp9 = tintColor;
  }
  let backgroundColor = toolbarColors.backgroundColor;
  if (backgroundColor > null) {
    backgroundColor = closure_11.DEFAULT_TOOLBAR_BACKGROUND_COLOR();
  }
  const items = [, ];
  items[0] = useResult;
  items[1] = tmp4;
  const callback = closure_3().useCallback(() => {

  closure_1(false);
  if (closure_2 <= null) {
    closure_2();
  }

}, items);
  const warnOnce = closure_7.useWarnOnce("Stack.Toolbar.Menu `cornerRadius` is deprecated and has no effect on Android. The Material 3 Expressive menu sets the corner shape of each group. Remove the `cornerRadius` prop.", arg0.cornerRadius !== undefined);
  const obj1 = { value: callback, children: null };
  const jsx = closure_2().jsx;
  const obj20 = { containerColor: backgroundColor, children: arg0.children };
  obj1.children = closure_2().jsx(closure_24, obj20);
  const jsxResult = jsx(tmp5, obj1);
  if (useResult < null) {
    const jsxs2 = closure_2().jsxs;
    const obj21 = { onClick: null, enabled: null, shape: null, elementColors: null, children: null };
    obj21.onClick = function onClick() {

  if (!closure_0.disabled) {
    closure_1(true);
  }

};
    obj21.enabled = !arg0.disabled;
    const jsxs3 = closure_2().jsxs;
    if (useResult1 > null) {
      useResult1 = { index: 0, count: 1 };
    }
    obj21.shape = useResult1;
    const obj22 = { textColor: null, leadingIconColor: null, trailingIconColor: null };
    obj22.textColor = tintColor;
    obj22.leadingIconColor = tintColor;
    obj22.trailingIconColor = tintColor;
    obj21.elementColors = obj22;
    let source = arg0.source;
    if (source) {
      const obj23 = { children: null };
      const jsx6 = closure_2().jsx;
      const LeadingIcon = DropdownMenuItem.LeadingIcon;
      const obj24 = { source: null, tint: null, size: null };
      obj24.source = arg0.source;
      obj24.tint = tmp9;
      obj24.size = closure_18;
      obj23.children = closure_2().jsx(Icon, obj24);
      source = jsx6(LeadingIcon, obj23);
    }
    const obj25 = { children: null };
    const items1 = [, , ];
    items1[0] = source;
    const obj26 = { children: null };
    const jsx7 = closure_2().jsx;
    const Text2 = DropdownMenuItem.Text;
    const obj27 = { children: null };
    obj27.children = arg0.label;
    obj26.children = closure_2().jsx(Text, obj27);
    items1[1] = jsx7(Text2, obj26);
    const obj28 = { children: null };
    const jsx8 = closure_2().jsx;
    const TrailingIcon = DropdownMenuItem.TrailingIcon;
    const obj29 = { source: null, tint: null, size: null };
    obj29.source = closure_14;
    obj29.tint = tintColor;
    obj29.size = closure_18;
    obj28.children = closure_2().jsx(Icon, obj29);
    items1[2] = jsx8(TrailingIcon, obj28);
    obj21.children = items1;
    const items2 = [, ];
    items2[0] = jsxs3(DropdownMenuItem, obj21);
    const obj30 = { expanded: null, onDismissRequest: null, anchorPosition: "end", modifiers: null, children: null };
    obj30.expanded = tmp3;
    obj30.onDismissRequest = function onDismissRequest() {

  return closure_1(false);

};
    const jsx9 = closure_2().jsx;
    const items3 = [];
    items3[0] = verticalScroll();
    obj30.modifiers = items3;
    obj30.children = jsxResult;
    items2[1] = jsx9(DropdownMenuPopup, obj30);
    obj25.children = items2;
    return jsxs2(Box, obj25);
  } else if (arg0.source) {
    let items4;
    const obj31 = { onClick: null, enabled: null, colors: null, modifiers: null, children: null };
    obj31.onClick = function onClick() {

  return closure_1(true);

};
    obj31.enabled = !arg0.disabled;
    const jsx2 = closure_2().jsx;
    obj31.colors = closure_12.getIconButtonContainerColors(toolbarColors.buttonContainerColor);
    if (toolbarColors.buttonContainerColor) {
      items4 = [];
    } else {
      items4 = [];
      items4[0] = background(backgroundColor);
    }
    obj31.modifiers = items4;
    const obj32 = { source: null, tint: null, size: 24, contentDescription: null };
    obj32.source = arg0.source;
    obj32.tint = tmp9;
    const jsx3 = closure_2().jsx;
    obj32.contentDescription = closure_9.getBadgeContentDescription(arg0.accessibilityLabel, arg0.badge);
    obj31.children = jsx3(Icon, obj32);
    const obj33 = { visible: null, children: null };
    obj33.visible = !arg0.hidden;
    const jsx2Result = jsx2(IconButton, obj31);
    const jsx4 = closure_2().jsx;
    const AnimatedItemContainer = closure_6.AnimatedItemContainer;
    const obj34 = { children: null };
    const jsxs = closure_2().jsxs;
    const obj35 = { badge: null, disabled: null, children: null };
    ({ badge: obj8.badge, disabled: obj8.disabled } = arg0);
    obj35.children = jsx2Result;
    const items5 = [, ];
    items5[0] = closure_2().jsx(closure_9.ToolbarItemBadge, obj35);
    const obj36 = { expanded: null, onDismissRequest: null, modifiers: null, children: null };
    obj36.expanded = tmp3;
    obj36.onDismissRequest = function onDismissRequest() {

  return closure_1(false);

};
    const jsx5 = closure_2().jsx;
    const items6 = [];
    items6[0] = verticalScroll();
    obj36.modifiers = items6;
    obj36.children = jsxResult;
    items5[1] = jsx5(DropdownMenuPopup, obj36);
    obj34.children = items5;
    obj33.children = jsxs(Box, obj34);
    return jsx4(AnimatedItemContainer, obj33);
  } else {
    return null;
  }

};
  closure_26 = function NativeToolbarMenuAction() {
  var arg0;

  let DropdownMenuItem;
  let Icon;
  let SelectableDropdownMenuItem;
  let str;
  let tintColor;
  closure_129_0 = arg0;
  const expoUI = closure_4.requireExpoUI(closure_16).expoUI;
  ({ DropdownMenuItem, Icon, SelectableDropdownMenuItem } = expoUI);
  const Text = expoUI.Text;
  const useResult = closure_3().use(closure_19);
  closure_129_1 = useResult;
  let useResult1 = closure_3().use(closure_20);
  if (useResult1 > null) {
    useResult1 = { index: 0, count: 1 };
  }
  const toolbarColors = closure_10.useToolbarColors();
  if (arg0.destructive) {
    tintColor = closure_11.DEFAULT_DESTRUCTIVE_COLOR();
  } else {
    tintColor = toolbarColors.tintColor;
    if (tintColor > null) {
      tintColor = closure_11.DEFAULT_TOOLBAR_TINT_COLOR();
    }
  }
  let backgroundColor = toolbarColors.backgroundColor;
  if (backgroundColor > null) {
    backgroundColor = closure_11.DEFAULT_TOOLBAR_BACKGROUND_COLOR();
  }
  const items = [, , ];
  ({ onPress: arr[0], unstable_keepPresented: arr[1] } = arg0);
  items[2] = useResult;
  const callback = closure_3().useCallback(() => {

  const onPress = closure_0.onPress;
  const tmp = closure_0;
  if (onPress <= null) {
    onPress();
  }
  if (!tmp.unstable_keepPresented) {
    if (closure_1 <= null) {
      tmp3();
    }
  }

}, items);
  if (typeof arg0.children === "string") {
    str = arg0.children;
  } else {
    const firstChildOfType = closure_8.getFirstChildOfType(arg0.children, closure_5.Label);
    str = undefined;
    if (firstChildOfType != null) {
      str = firstChildOfType.props.children;
    }
    if (str > null) {
      str = "";
    }
  }
  if (arg0.hidden) {
    return null;
  } else {
    let source = arg0.source;
    if (source) {
      const obj1 = { source: null, size: null };
      obj1.source = arg0.source;
      obj1.size = closure_18;
      source = closure_2().jsx(Icon, obj1);
    }
    const obj16 = { children: null };
    obj16.children = str;
    const jsxResult = closure_2().jsx(Text, obj16);
    if (arg0.isOn < undefined) {
      let obj20;
      const obj17 = { selected: null, onClick: null, enabled: null, shapes: null, colors: null, children: null };
      obj17.selected = arg0.isOn;
      obj17.onClick = callback;
      obj17.enabled = !arg0.disabled;
      obj17.shapes = useResult1;
      const obj18 = { textColor: null, leadingIconColor: null };
      obj18.textColor = tintColor;
      obj18.leadingIconColor = tintColor;
      const jsxs = closure_2().jsxs;
      if (arg0.destructive) {
        const obj19 = { selectedTextColor: null, selectedLeadingIconColor: null };
        obj19.selectedTextColor = tintColor;
        obj19.selectedLeadingIconColor = tintColor;
        obj20 = obj19;
      } else {
        obj20 = {};
      }
      HermesBuiltin.arraySpread(obj18, obj20);
      obj18.containerColor = backgroundColor;
      obj18.disabledContainerColor = backgroundColor;
      obj17.colors = obj18;
      const obj21 = { children: null };
      obj21.children = jsxResult;
      const items1 = [, , ];
      items1[0] = closure_2().jsx(SelectableDropdownMenuItem.Text, obj21);
      let jsxResult1 = source;
      if (jsxResult1) {
        const obj22 = { children: null };
        obj22.children = source;
        jsxResult1 = closure_2().jsx(SelectableDropdownMenuItem.LeadingIcon, obj22);
      }
      items1[1] = jsxResult1;
      const obj23 = { children: null };
      const jsx = closure_2().jsx;
      const SelectedLeadingIcon = SelectableDropdownMenuItem.SelectedLeadingIcon;
      const obj24 = { source: null, size: null };
      obj24.source = closure_15;
      obj24.size = closure_18;
      obj23.children = closure_2().jsx(Icon, obj24);
      items1[2] = jsx(SelectedLeadingIcon, obj23);
      obj17.children = items1;
      return jsxs(SelectableDropdownMenuItem, obj17);
    } else {
      const obj25 = { onClick: null, enabled: null, shape: null, elementColors: null, children: null };
      obj25.onClick = callback;
      obj25.enabled = !arg0.disabled;
      obj25.shape = useResult1;
      const obj26 = { textColor: null, leadingIconColor: null };
      obj26.textColor = tintColor;
      obj26.leadingIconColor = tintColor;
      obj25.elementColors = obj26;
      const jsxs2 = closure_2().jsxs;
      const obj27 = { children: null };
      obj27.children = jsxResult;
      const items2 = [, ];
      items2[0] = closure_2().jsx(DropdownMenuItem.Text, obj27);
      let jsxResult2 = source;
      if (jsxResult2) {
        const obj28 = { children: null };
        obj28.children = source;
        jsxResult2 = closure_2().jsx(DropdownMenuItem.LeadingIcon, obj28);
      }
      items2[1] = jsxResult2;
      obj25.children = items2;
      return jsxs2(DropdownMenuItem, obj25);
    }
  }

};
}
