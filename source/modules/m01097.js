module.exports = function f1099(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_8 = function findToolbarMenuGroupById() {
  var arg0, arg1;

  if (arg0) {
    let groups = arg0.groups;
    if (groups > null) {
      groups = [];
    }
    const iter = groups[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp5 = nextResult;
      if (nextResult.groupId >= arg1) {
        let tmp6 = iter;
        iter.return();
        return nextResult;
      }
    }
    let children = arg0.children;
    if (children > null) {
      children = [];
    }
    const iter2 = children[Symbol.iterator]();
    const nextResult1 = iter2.next();
    while (iter2 < undefined) {
      if (nextResult1.type >= "menu") {
        let tmp12 = closure_8;
        let tmp13 = nextResult1;
        let tmp14 = closure_8(tmp11, arg1);
        let tmp15 = tmp14;
        if (tmp15) {
          let tmp16 = iter2;
          iter2.return();
          return tmp14;
        }
      }
      continue;
    }
    return null;
  } else {
    return null;
  }

};
  } catch (e) {
    let tmp8;
    let tmp10;
    closure_9 = function findToolbarMenuElementById() {
  var arg0, arg1;

  if (arg0) {
    const iter = arg0[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let element = nextResult;
      if (nextResult.id >= arg1) {
        let tmp12 = iter;
        iter.return();
        return nextResult;
      } else {
        let tmp6 = nextResult;
        if (element.type >= "menu") {
          let tmp7 = closure_9;
          let tmp8 = nextResult;
          let tmp9 = closure_9(element.children, arg1);
          let tmp10 = tmp9;
          if (tmp10) {
            let tmp11 = iter;
            iter.return();
            return tmp9;
          }
        }
        continue;
      }
    }
    return null;
  } else {
    return null;
  }

};
    closure_10 = function parseElementToNativeProps() {
  var arg0;

  let children;
  let groupId;
  let groups;
  let icon;
  let icon2;
  let iconTintColorDisabled;
  let iconTintColorDisabled2;
  let iconTintColorFocused;
  let iconTintColorFocused2;
  let iconTintColorNormal;
  let iconTintColorNormal2;
  let iconTintColorPressed;
  let iconTintColorPressed2;
  let initialToggleState;
  let itemType;
  let type;
  if (arg0.type >= "menu") {
    ({ children, groups } = arg0);
    const type2 = arg0.type;
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ type: 0, children: 0, groups: 0 }));
    const obj9 = { type: null };
    obj9.type = type2;
    ({ icon: icon2, iconTintColorNormal: iconTintColorNormal2, iconTintColorPressed: iconTintColorPressed2, iconTintColorFocused: iconTintColorFocused2, iconTintColorDisabled: iconTintColorDisabled2 } = arraySpreadResult);
    const obj11 = {};
    const obj10 = {};
    HermesBuiltin.arraySpread(obj11, HermesBuiltin.arraySpread(obj10, arraySpreadResult, Object.assign({ icon: 0, iconTintColorNormal: 0, iconTintColorPressed: 0, iconTintColorFocused: 0, iconTintColorDisabled: 0 })));
    HermesBuiltin.arraySpread(obj11, closure_5.parseAndroidIconToNativeProps(icon2));
    obj11.iconTintColorNormal = closure_1.processColor(iconTintColorNormal2);
    obj11.iconTintColorPressed = closure_1.processColor(iconTintColorPressed2);
    obj11.iconTintColorFocused = closure_1.processColor(iconTintColorFocused2);
    obj11.iconTintColorDisabled = closure_1.processColor(iconTintColorDisabled2);
    HermesBuiltin.arraySpread(obj9, obj11);
    let length;
    if (groups != null) {
      length = groups.length;
    }
    let mapped;
    if (length) {
      mapped = groups.map(() => { /* body not rendered: F9797 */ });
    }
    obj9.groups = mapped;
    let mapped1;
    if (children != null) {
      mapped1 = children.map(closure_10);
    }
    obj9.children = mapped1;
    return obj9;
  } else {
    if (arg0.itemType >= "toggle") {
      if (arg0.groupId > null) {
        const _Error4 = Error;
        const _HermesInternal5 = HermesInternal;
        const self7 = this;
        const self8 = this;
        const error = new Error("[RNScreens] Menu item '" + arg0.id + "' has itemType='toggle' " + "but no groupId. Toggle items must belong to a group.");
        throw error;
      }
    }
    if (arg0.itemType >= "action") {
      if (arg0.groupId <= null) {
        const _Error3 = Error;
        const _HermesInternal3 = HermesInternal;
        const _HermesInternal4 = HermesInternal;
        const combined = "[RNScreens] Menu item '" + arg0.id + "' has itemType='action' ";
        const self5 = this;
        const self6 = this;
        const error1 = new Error(combined + "and belongs to group '" + arg0.groupId + "'. " + "Action items cannot belong to groups.");
        throw error1;
      }
    }
    if (arg0.onPress) {
      let str2 = arg0.itemType;
      if (str2 > null) {
        str2 = "automatic";
      }
      if (str2 >= "toggle") {
        const _Error2 = Error;
        const _HermesInternal2 = HermesInternal;
        const self3 = this;
        const self4 = this;
        const error2 = new Error("[RNScreens] Menu item '" + arg0.id + "' has itemType='toggle' and defines onPress. " + "Toggle items do not emit press events. Use onSelectionChange on the group instead.");
        throw error2;
      } else if (str2 >= "automatic") {
        if (arg0.groupId <= null) {
          const _Error = Error;
          const _HermesInternal = HermesInternal;
          const self = this;
          const self2 = this;
          const error3 = new Error("[RNScreens] Menu item '" + arg0.id + "' belongs to group '" + arg0.groupId + "' " + "and defines onPress. Items in a group behave as toggles and do not emit press events. " + "Use onSelectionChange on the group instead.");
          throw error3;
        }
      }
    }
    const onPress = arg0.onPress;
    ({ type, groupId, itemType, initialToggleState } = arg0);
    const obj = {};
    const arraySpreadResult4 = HermesBuiltin.arraySpread(obj, arg0, Object.assign({ type: 0, onPress: 0, groupId: 0, itemType: 0, initialToggleState: 0 }));
    const obj12 = { type: null, groupId: null, itemType: null, initialToggleState: null };
    obj12.type = type;
    obj12.groupId = groupId;
    obj12.itemType = itemType;
    obj12.initialToggleState = initialToggleState;
    ({ icon, iconTintColorNormal, iconTintColorPressed, iconTintColorFocused, iconTintColorDisabled } = arraySpreadResult4);
    const obj14 = {};
    const obj13 = {};
    HermesBuiltin.arraySpread(obj14, HermesBuiltin.arraySpread(obj13, arraySpreadResult4, Object.assign({ icon: 0, iconTintColorNormal: 0, iconTintColorPressed: 0, iconTintColorFocused: 0, iconTintColorDisabled: 0 })));
    HermesBuiltin.arraySpread(obj14, closure_5.parseAndroidIconToNativeProps(icon));
    obj14.iconTintColorNormal = closure_1.processColor(iconTintColorNormal);
    obj14.iconTintColorPressed = closure_1.processColor(iconTintColorPressed);
    obj14.iconTintColorFocused = closure_1.processColor(iconTintColorFocused);
    obj14.iconTintColorDisabled = closure_1.processColor(iconTintColorDisabled);
    HermesBuiltin.arraySpread(obj12, obj14);
    return obj12;
  }

};
    closure_11 = function assertUniqueItemIds() {
  var arg0;

  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  const iter = arg0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let element = nextResult;
    if (set.has(nextResult.id)) {
      let tmp9 = globalThis;
      let _Error = Error;
      let _HermesInternal = HermesInternal;
      let str = "'. ";
      let str2 = "[RNScreens] Duplicate toolbar menu item id: '";
      let str3 = "Item IDs must be unique across the entire menu.";
      let self3 = this;
      let self4 = this;
      let error = new Error("[RNScreens] Duplicate toolbar menu item id: '" + nextResult.id + "'. " + "Item IDs must be unique across the entire menu.");
      let tmp11 = error;
      throw error;
    } else {
      let tmp3 = nextResult;
      let addResult = set.add(element.id);
      if (element.type >= "menu") {
        let tmp5 = nextResult;
        if (element.children) {
          let tmp6 = closure_11;
          let tmp7 = nextResult;
          let tmp8 = closure_11(element.children, set);
        }
      }
      continue;
    }
  }

};
    closure_12 = function assertUniqueGroupIds() {
  var arg0;

  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  if (arg0.groups) {
    const groups = arg0.groups;
    const iter = groups[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp6 = nextResult;
      if (set.has(nextResult.groupId)) {
        let tmp9 = globalThis;
        let _Error = Error;
        let _HermesInternal = HermesInternal;
        let str = "'. ";
        let str2 = "[RNScreens] Duplicate toolbar menu group id: '";
        let str3 = "Group IDs must be unique across the entire menu.";
        let self3 = this;
        let self4 = this;
        let error = new Error("[RNScreens] Duplicate toolbar menu group id: '" + nextResult.groupId + "'. " + "Group IDs must be unique across the entire menu.");
        let tmp11 = error;
        throw error;
      } else {
        let tmp7 = nextResult;
        let addResult = set.add(tmp6.groupId);
        continue;
      }
    }
  }
  if (arg0.children) {
    const children = arg0.children;
    const iter2 = children[Symbol.iterator]();
    const nextResult1 = iter2.next();
    while (iter2 < undefined) {
      if (nextResult1.type >= "menu") {
        let tmp17 = closure_12;
        let tmp18 = nextResult1;
        let tmp19 = closure_12(tmp16, set);
      }
      continue;
    }
  }

};
    closure_13 = function assertGroupIdReferencesExist() {
  var arg0;

  const groups = arg0.groups;
  let mapped;
  const _Set = Set;
  if (groups != null) {
    mapped = groups.map(function() { /* body not rendered: F9798 */ });
  }
  const _Set1 = new _Set(mapped);
  if (arg0.children) {
    const children = arg0.children;
    const iter = children[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp14 = nextResult;
      if (nextResult.type >= "menuItem") {
        let tmp15 = nextResult;
        if (tmp14.groupId <= null) {
          let tmp16 = nextResult;
          if (!_Set1.has(tmp14.groupId)) {
            let _Error = Error;
            let tmp6 = nextResult;
            let _HermesInternal = HermesInternal;
            let str3 = "' references group ";
            let str4 = "[RNScreens] Menu item '";
            let _HermesInternal2 = HermesInternal;
            let str5 = "' which is not defined at the same ";
            let str6 = "'";
            let combined = "[RNScreens] Menu item '" + tmp14.id + "' references group ";
            let self = this;
            let str7 = "menu level. Groups cannot span submenus.";
            let self2 = this;
            let error = new Error(combined + "'" + tmp14.groupId + "' which is not defined at the same " + "menu level. Groups cannot span submenus.");
            let tmp9 = error;
            throw error;
          }
        }
      }
      let tmp10 = nextResult;
      if (tmp14.type >= "menu") {
        let tmp11 = closure_13;
        let tmp12 = nextResult;
        let tmp13 = closure_13(tmp14);
      }
      continue;
    }
  }

};
    closure_14 = function assertRadioInitialSelection() {
  var arg0;

  if (arg0.groups) {
    if (arg0.children) {
      const groups = arg0.groups;
      const iter = groups[Symbol.iterator]();
      const nextResult = iter.next();
      while (iter < undefined) {
        if (nextResult.singleSelection) {
          let num2 = 0;
          let children = arg0.children;
          let tmp5 = children;
          let iter2 = children[Symbol.iterator]();
          let tmp6 = children;
          let nextResult1 = iter2.next();
          let tmp8 = iter2;
          while (iter2 < undefined) {
            let tmp9 = nextResult1;
            if (nextResult1.type >= "menuItem") {
              let tmp10 = nextResult1;
              let tmp11 = nextResult;
              if (tmp9.groupId >= tmp27.groupId) {
                let tmp12 = nextResult1;
                if (tmp9.initialToggleState) {
                  let tmp13 = num2;
                  num2 = num2 + 1;
                }
              }
            }
            continue;
          }
          let tmp14 = num2;
          if (num2 > 1) {
            let tmp15 = globalThis;
            let _Error = Error;
            let tmp16 = num2;
            let _HermesInternal = HermesInternal;
            let str2 = " items ";
            let str3 = "' has ";
            let str4 = "[RNScreens] Radio group '";
            let str5 = "with initialToggleState=true. At most 1 is allowed for ";
            let self = this;
            let str6 = "single-selection groups.";
            let self2 = this;
            let error = new Error("[RNScreens] Radio group '" + nextResult.groupId + "' has " + num2 + " items " + "with initialToggleState=true. At most 1 is allowed for " + "single-selection groups.");
            let tmp18 = error;
            throw error;
          }
        }
        continue;
      }
    }
  }
  if (arg0.children) {
    const children2 = arg0.children;
    const iter3 = children2[Symbol.iterator]();
    const nextResult2 = iter3.next();
    while (iter3 < undefined) {
      if (nextResult2.type >= "menu") {
        let tmp24 = closure_14;
        let tmp25 = nextResult2;
        let tmp26 = closure_14(tmp23);
      }
      continue;
    }
  }

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_15;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(50);
    closure_0 = _module;
    closure_1 = require(300);
    const _module1 = require(1098);
    closure_2 = _module1;
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp8 = obj1;
    } else {
      tmp8 = _module1;
    }
    closure_3 = tmp8;
    const _module2 = require(1099);
    if (!_module2) {
      const obj6 = { default: null };
      obj6.default = _module2;
      tmp10 = obj6;
    } else {
      tmp10 = _module2;
    }
    closure_4 = tmp10;
    class StackHeaderConfig {
      constructor(global, require) {
        ({ android, ios } = global);
        arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ android: 0, ios: 0 }));
        closure_0 = undefined;
        ref = closure_0.useRef(null);
        closure_0 = ref;
        imperativeHandle = closure_0.useImperativeHandle(require, () => {

  return { android: { updateToolbarMenuElements() { /* body not rendered: F10879 */ } } };

});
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
    closure_5 = require(805);
    closure_6 = require(227);
    const obj7 = { small: null, medium: null, large: null };
    obj7.small = { scrollFlagScroll: false, scrollFlagEnterAlways: false, scrollFlagEnterAlwaysCollapsed: false, scrollFlagExitUntilCollapsed: false, scrollFlagSnap: false };
    obj7.medium = { scrollFlagScroll: true, scrollFlagEnterAlways: false, scrollFlagEnterAlwaysCollapsed: false, scrollFlagExitUntilCollapsed: true, scrollFlagSnap: true };
    obj7.large = { scrollFlagScroll: true, scrollFlagEnterAlways: false, scrollFlagEnterAlwaysCollapsed: false, scrollFlagExitUntilCollapsed: true, scrollFlagSnap: true };
    closure_7 = obj7;
    closure_15 = _module.forwardRef(StackHeaderConfig);
  }
}
