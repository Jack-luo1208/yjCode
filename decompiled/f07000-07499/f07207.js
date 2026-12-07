function StackHeaderConfig(arg0, arg1) {
  let android;
  let backButtonIcon;
  let backgroundSubview;
  let centerSubview;
  let ios;
  let leadingSubview;
  let obj12;
  let scrollFlagEnterAlways;
  let scrollFlagEnterAlwaysCollapsed;
  let scrollFlagExitUntilCollapsed;
  let scrollFlagScroll;
  let scrollFlagSnap;
  let toolbarMenu;
  let trailingSubview;
  ({ android, ios } = arg0);
  closure_0 = undefined;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ android: 0, ios: 0 }));
  const ref = closure_0.useRef(null);
  closure_0 = ref;
  const imperativeHandle = closure_0.useImperativeHandle(arg1, () => { /* body not rendered: F9796 */ });
  if (android > null) {
    android = {};
  }
  ({ backgroundSubview, leadingSubview, centerSubview, trailingSubview, backButtonIcon, scrollFlagScroll, scrollFlagEnterAlways, scrollFlagEnterAlwaysCollapsed, scrollFlagExitUntilCollapsed, scrollFlagSnap, toolbarMenu } = android);
  closure_129_0 = toolbarMenu;
  const toolbarMenuGroupDividerEnabled = android.toolbarMenuGroupDividerEnabled;
  const arraySpreadResult1 = HermesBuiltin.arraySpread({}, android, Object.assign({ backgroundSubview: 0, leadingSubview: 0, centerSubview: 0, trailingSubview: 0, backButtonIcon: 0, scrollFlagScroll: 0, scrollFlagEnterAlways: 0, scrollFlagEnterAlwaysCollapsed: 0, scrollFlagExitUntilCollapsed: 0, scrollFlagSnap: 0, toolbarMenu: 0, toolbarMenuGroupDividerEnabled: 0 }));
  let length;
  if (toolbarMenu != null) {
    const children = toolbarMenu.children;
    if (children != null) {
      length = children.length;
    }
  }
  let tmp7;
  if (length) {
    closure_11(toolbarMenu.children);
    closure_12(toolbarMenu);
    closure_13(toolbarMenu);
    closure_14(toolbarMenu);
    const groups = toolbarMenu.groups;
    let length1;
    if (groups != null) {
      length1 = groups.length;
    }
    let mapped;
    if (length1) {
      mapped = groups.map(() => { /* body not rendered: F9797 */ });
    }
    const obj = { groups: null, children: null };
    obj.groups = mapped;
    const children1 = toolbarMenu.children;
    obj.children = children1.map(closure_10);
    tmp7 = obj;
  }
  if (backButtonIcon) {
    if (backButtonIcon.type >= "imageSource") {
      const Image = closure_1.Image;
      const assetSource = Image.resolveAssetSource(backButtonIcon.imageSource);
      if (!assetSource) {
        const _console = console;
        console.error("[RNScreens] failed to resolve an asset for back button icon");
      }
      const obj1 = { backButtonImageIconResource: null };
      const tmp26 = assetSource || undefined;
      obj1.backButtonImageIconResource = tmp26;
      obj12 = obj1;
    } else if (backButtonIcon.type >= "drawableResource") {
      const obj11 = { backButtonDrawableIconResourceName: null };
      obj11.backButtonDrawableIconResourceName = backButtonIcon.name;
      obj12 = obj11;
    } else {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("[RNScreens] Incorrect icon format for Android. You must provide `imageSource` or `drawableResource`.");
      throw error;
    }
  } else {
    obj12 = {};
  }
  let str5 = arraySpreadResult1.type;
  const tmp27 = closure_7;
  if (str5 > null) {
    str5 = "small";
  }
  if (scrollFlagScroll > null) {
    scrollFlagScroll = tmp28.scrollFlagScroll;
  }
  const obj13 = { scrollFlagScroll, scrollFlagEnterAlways: null, scrollFlagEnterAlwaysCollapsed: null, scrollFlagExitUntilCollapsed: null, scrollFlagSnap: null };
  if (scrollFlagEnterAlways > null) {
    scrollFlagEnterAlways = tmp28.scrollFlagEnterAlways;
  }
  obj13.scrollFlagEnterAlways = scrollFlagEnterAlways;
  if (scrollFlagEnterAlwaysCollapsed > null) {
    scrollFlagEnterAlwaysCollapsed = tmp28.scrollFlagEnterAlwaysCollapsed;
  }
  obj13.scrollFlagEnterAlwaysCollapsed = scrollFlagEnterAlwaysCollapsed;
  if (scrollFlagExitUntilCollapsed > null) {
    scrollFlagExitUntilCollapsed = tmp28.scrollFlagExitUntilCollapsed;
  }
  obj13.scrollFlagExitUntilCollapsed = scrollFlagExitUntilCollapsed;
  if (scrollFlagSnap > null) {
    scrollFlagSnap = tmp28.scrollFlagSnap;
  }
  obj13.scrollFlagSnap = scrollFlagSnap;
  const tmp29 = closure_6;
  const obj14 = { ref, collapsable: false, style: closure_1.StyleSheet.absoluteFill, toolbarMenu: tmp7, toolbarMenuGroupDividerEnabled, onToolbarMenuItemPress: function handleToolbarMenuItemPress() { /* body not rendered: F9794 */ }, onToolbarMenuGroupSelectionChange: function handleToolbarMenuGroupSelectionChange() { /* body not rendered: F9795 */ } };
  const jsxs = closure_6.jsxs;
  const _default = closure_3.default;
  HermesBuiltin.arraySpread(obj14, arraySpreadResult);
  HermesBuiltin.arraySpread(obj14, arraySpreadResult1);
  HermesBuiltin.arraySpread(obj14, obj12);
  HermesBuiltin.arraySpread(obj14, obj13);
  let jsxResult = backgroundSubview;
  if (jsxResult) {
    const element = { type: "background", collapseMode: null, children: null };
    element.collapseMode = backgroundSubview.collapseMode;
    const jsx = tmp29.jsx;
    const _default2 = closure_4.default;
    element.children = backgroundSubview.render();
    jsxResult = jsx(_default2, element);
  }
  const items = [, , , ];
  items[0] = jsxResult;
  let jsx2Result = leadingSubview;
  if (jsx2Result) {
    const element1 = { type: "leading", children: null };
    const jsx2 = tmp29.jsx;
    const _default3 = closure_4.default;
    element1.children = leadingSubview.render();
    jsx2Result = jsx2(_default3, element1);
  }
  items[1] = jsx2Result;
  let jsx3Result = centerSubview;
  if (jsx3Result) {
    const element2 = { type: "center", children: null };
    const jsx3 = tmp29.jsx;
    const _default4 = closure_4.default;
    element2.children = centerSubview.render();
    jsx3Result = jsx3(_default4, element2);
  }
  items[2] = jsx3Result;
  let jsx4Result = trailingSubview;
  if (jsx4Result) {
    const element3 = { type: "trailing", children: null };
    const jsx4 = tmp29.jsx;
    const _default5 = closure_4.default;
    element3.children = trailingSubview.render();
    jsx4Result = jsx4(_default5, element3);
  }
  items[3] = jsx4Result;
  obj14.children = items;
  return jsxs(_default, obj14);
}
