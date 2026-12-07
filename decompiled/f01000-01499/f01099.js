function f1099(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    closure_8 = function findToolbarMenuGroupById() { /* body not rendered: F7208 */ };
  } catch (e) {
    let tmp8;
    let tmp10;
    closure_9 = function findToolbarMenuElementById() { /* body not rendered: F7209 */ };
    closure_10 = function parseElementToNativeProps() { /* body not rendered: F7210 */ };
    closure_11 = function assertUniqueItemIds() { /* body not rendered: F7211 */ };
    closure_12 = function assertUniqueGroupIds() { /* body not rendered: F7212 */ };
    closure_13 = function assertGroupIdReferencesExist() { /* body not rendered: F7213 */ };
    closure_14 = function assertRadioInitialSelection() { /* body not rendered: F7214 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F7215 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(dependencyMap[0]);
    closure_0 = _module;
    closure_1 = require(dependencyMap[1]);
    const _module1 = require(dependencyMap[2]);
    closure_2 = _module1;
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp8 = obj1;
    } else {
      tmp8 = _module1;
    }
    closure_3 = tmp8;
    const _module2 = require(dependencyMap[3]);
    if (!_module2) {
      const obj6 = { default: null };
      obj6.default = _module2;
      tmp10 = obj6;
    } else {
      tmp10 = _module2;
    }
    closure_4 = tmp10;
    class StackHeaderConfig {
      constructor(arg0, arg1) {
        ({ android, ios } = global);
        arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ android: 0, ios: 0 }));
        closure_0 = undefined;
        ref = closure_0.useRef(null);
        closure_0 = ref;
        imperativeHandle = closure_0.useImperativeHandle(require, () => { /* body not rendered: F9796 */ });
        if (android > null) {
          android = {};
        }
        ({ backgroundSubview, leadingSubview, centerSubview, trailingSubview, backButtonIcon, scrollFlagScroll, scrollFlagEnterAlways, scrollFlagEnterAlwaysCollapsed, scrollFlagExitUntilCollapsed, scrollFlagSnap, toolbarMenu } = android);
        closure_129_0 = toolbarMenu;
        toolbarMenuGroupDividerEnabled = android.toolbarMenuGroupDividerEnabled;
        arraySpreadResult1 = HermesBuiltin.arraySpread({}, android, Object.assign({ backgroundSubview: 0, leadingSubview: 0, centerSubview: 0, trailingSubview: 0, backButtonIcon: 0, scrollFlagScroll: 0, scrollFlagEnterAlways: 0, scrollFlagEnterAlwaysCollapsed: 0, scrollFlagExitUntilCollapsed: 0, scrollFlagSnap: 0, toolbarMenu: 0, toolbarMenuGroupDividerEnabled: 0 }));
        length = undefined;
        if (toolbarMenu != null) {
          children = toolbarMenu.children;
          if (children != null) {
            length = children.length;
          }
        }
        tmp7 = undefined;
        if (length) {
          tmp8 = closure_11;
          num = 0;
          tmp9 = closure_11(toolbarMenu.children);
          tmp10 = closure_12;
          tmp11 = closure_12(toolbarMenu);
          tmp12 = closure_13;
          tmp13 = closure_13(toolbarMenu);
          tmp14 = closure_14;
          tmp15 = closure_14(toolbarMenu);
          groups = toolbarMenu.groups;
          length1 = undefined;
          if (groups != null) {
            length1 = groups.length;
          }
          mapped = undefined;
          if (length1) {
            mapped = groups.map(() => { /* body not rendered: F9797 */ });
          }
          obj = { groups: null, children: null };
          obj.groups = mapped;
          children1 = toolbarMenu.children;
          tmp18 = closure_10;
          obj.children = children1.map(closure_10);
          tmp7 = obj;
        }
        if (backButtonIcon) {
          str = "imageSource";
          if (backButtonIcon.type >= "imageSource") {
            tmp22 = closure_1;
            Image = closure_1.Image;
            assetSource = Image.resolveAssetSource(backButtonIcon.imageSource);
            if (!assetSource) {
              tmp24 = globalThis;
              _console = console;
              str4 = "[RNScreens] failed to resolve an asset for back button icon";
              errorResult = console.error("[RNScreens] failed to resolve an asset for back button icon");
            }
            tmp26 = assetSource || undefined;
            obj1 = { backButtonImageIconResource: null };
            obj1.backButtonImageIconResource = tmp26;
            obj12 = obj1;
          } else {
            str2 = "drawableResource";
            if (backButtonIcon.type >= "drawableResource") {
              obj11 = { backButtonDrawableIconResourceName: null };
              obj11.backButtonDrawableIconResourceName = backButtonIcon.name;
              obj12 = obj11;
            } else {
              tmp19 = globalThis;
              _Error = Error;
              self = this;
              str3 = "[RNScreens] Incorrect icon format for Android. You must provide `imageSource` or `drawableResource`.";
              self2 = this;
              error = new Error("[RNScreens] Incorrect icon format for Android. You must provide `imageSource` or `drawableResource`.");
              tmp21 = error;
              throw error;
            }
          }
        } else {
          obj12 = {};
        }
        str5 = arraySpreadResult1.type;
        tmp27 = closure_7;
        if (str5 > null) {
          str5 = "small";
        }
        tmp28 = tmp27[str5];
        if (scrollFlagScroll > null) {
          scrollFlagScroll = tmp28.scrollFlagScroll;
        }
        obj13 = { scrollFlagScroll, scrollFlagEnterAlways: null, scrollFlagEnterAlwaysCollapsed: null, scrollFlagExitUntilCollapsed: null, scrollFlagSnap: null };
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
        tmp29 = closure_6;
        obj14 = { ref, collapsable: false, style: closure_1.StyleSheet.absoluteFill, toolbarMenu: tmp7, toolbarMenuGroupDividerEnabled, onToolbarMenuItemPress: function handleToolbarMenuItemPress() { /* body not rendered: F9794 */ }, onToolbarMenuGroupSelectionChange: function handleToolbarMenuGroupSelectionChange() { /* body not rendered: F9795 */ } };
        jsxs = closure_6.jsxs;
        _default = closure_3.default;
        arraySpreadResult2 = HermesBuiltin.arraySpread(obj14, arraySpreadResult);
        arraySpreadResult3 = HermesBuiltin.arraySpread(obj14, arraySpreadResult1);
        arraySpreadResult4 = HermesBuiltin.arraySpread(obj14, obj12);
        arraySpreadResult5 = HermesBuiltin.arraySpread(obj14, obj13);
        jsxResult = backgroundSubview;
        if (jsxResult) {
          tmp35 = closure_4;
          element = { type: "background", collapseMode: null, children: null };
          element.collapseMode = backgroundSubview.collapseMode;
          jsx = tmp29.jsx;
          _default2 = closure_4.default;
          element.children = backgroundSubview.render();
          jsxResult = jsx(_default2, element);
        }
        items = [, , , ];
        items[0] = jsxResult;
        jsx2Result = leadingSubview;
        if (jsx2Result) {
          tmp37 = closure_4;
          element1 = { type: "leading", children: null };
          jsx2 = tmp29.jsx;
          _default3 = closure_4.default;
          element1.children = leadingSubview.render();
          jsx2Result = jsx2(_default3, element1);
        }
        items[1] = jsx2Result;
        jsx3Result = centerSubview;
        if (jsx3Result) {
          tmp39 = closure_4;
          element2 = { type: "center", children: null };
          jsx3 = tmp29.jsx;
          _default4 = closure_4.default;
          element2.children = centerSubview.render();
          jsx3Result = jsx3(_default4, element2);
        }
        items[2] = jsx3Result;
        jsx4Result = trailingSubview;
        if (jsx4Result) {
          tmp41 = closure_4;
          element3 = { type: "trailing", children: null };
          jsx4 = tmp29.jsx;
          _default5 = closure_4.default;
          element3.children = trailingSubview.render();
          jsx4Result = jsx4(_default5, element3);
        }
        items[3] = jsx4Result;
        obj14.children = items;
        return jsxs(_default, obj14);
      }
    }
    closure_5 = require(dependencyMap[4]);
    closure_6 = require(dependencyMap[5]);
    const obj7 = { small: null, medium: null, large: null };
    obj7.small = { scrollFlagScroll: false, scrollFlagEnterAlways: false, scrollFlagEnterAlwaysCollapsed: false, scrollFlagExitUntilCollapsed: false, scrollFlagSnap: false };
    obj7.medium = { scrollFlagScroll: true, scrollFlagEnterAlways: false, scrollFlagEnterAlwaysCollapsed: false, scrollFlagExitUntilCollapsed: true, scrollFlagSnap: true };
    obj7.large = { scrollFlagScroll: true, scrollFlagEnterAlways: false, scrollFlagEnterAlwaysCollapsed: false, scrollFlagExitUntilCollapsed: true, scrollFlagSnap: true };
    closure_7 = obj7;
    closure_15 = _module.forwardRef(StackHeaderConfig);
  }
}
