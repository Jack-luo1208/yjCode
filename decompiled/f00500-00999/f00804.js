function f804(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F5819 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  closure_1 = _module1;
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj4 = { default: null };
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_2 = tmp7;
  class TabsScreen {
    constructor(arg0) {
      ({ android, ios } = global);
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ android: 0, ios: 0 }));
      _default = closure_1_0.default;
      ref = _default.useRef(null);
      ({ onDidAppear, onDidDisappear, onWillAppear, onWillDisappear, children, style } = arraySpreadResult);
      arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ onDidAppear: 0, onDidDisappear: 0, onWillAppear: 0, onWillDisappear: 0, children: 0, style: 0 }));
      obj = { componentNodeRef: ref, onDidAppear, onDidDisappear, onWillAppear, onWillDisappear, screenKey: arraySpreadResult1.screenKey };
      lifecycleCallbacks = closure_1_3.useTabsScreen(obj).lifecycleCallbacks;
      icon = undefined;
      if (android != null) {
        icon = android.icon;
      }
      selectedIcon = undefined;
      if (android != null) {
        selectedIcon = android.selectedIcon;
      }
      result = closure_1_4.parseAndroidIconToNativeProps(icon);
      result1 = closure_1_4.parseAndroidIconToNativeProps(selectedIcon);
      obj1 = { imageIconResource: result.imageIconResource, drawableIconResourceName: result.drawableIconResourceName, iconTinting: null, selectedImageIconResource: null, selectedDrawableIconResourceName: null, selectedIconTinting: null };
      tinting = undefined;
      if (icon != null) {
        tinting = icon.tinting;
      }
      obj1.iconTinting = tinting;
      ({ imageIconResource: obj2.selectedImageIconResource, drawableIconResourceName: obj2.selectedDrawableIconResourceName } = result1);
      tinting1 = undefined;
      if (selectedIcon != null) {
        tinting1 = selectedIcon.tinting;
      }
      obj1.selectedIconTinting = tinting1;
      obj15 = { collapsable: false, style: null, ref };
      items = [, ];
      items[0] = style;
      items[1] = closure_1_7.fillParent;
      obj15.style = items;
      jsx = closure_1_5.jsx;
      _default2 = closure_1_2.default;
      arraySpreadResult2 = HermesBuiltin.arraySpread(obj15, lifecycleCallbacks);
      arraySpreadResult3 = HermesBuiltin.arraySpread(obj15, obj1);
      arraySpreadResult4 = HermesBuiltin.arraySpread(obj15, arraySpreadResult1);
      standardAppearance = undefined;
      if (android != null) {
        standardAppearance = android.standardAppearance;
      }
      tmp15 = undefined;
      if (standardAppearance) {
        ({ normal, selected, focused, disabled, tabBarItemTitleFontWeight, tabBarBackgroundColor, tabBarItemRippleColor, tabBarItemActiveIndicatorColor, tabBarItemBadgeBackgroundColor, tabBarItemBadgeTextColor } = standardAppearance);
        obj16 = {};
        tmp16 = standardAppearance;
        obj17 = {};
        tmp17 = obj17;
        arraySpreadResult5 = HermesBuiltin.arraySpread(obj17, HermesBuiltin.arraySpread(obj16, standardAppearance, Object.assign({ tabBarBackgroundColor: 0, tabBarItemRippleColor: 0, normal: 0, selected: 0, focused: 0, disabled: 0, tabBarItemActiveIndicatorColor: 0, tabBarItemTitleFontWeight: 0, tabBarItemBadgeBackgroundColor: 0, tabBarItemBadgeTextColor: 0 })));
        obj6 = closure_1_1;
        obj17.tabBarBackgroundColor = closure_1_1.processColor(tabBarBackgroundColor);
        obj17.tabBarItemRippleColor = closure_1_1.processColor(tabBarItemRippleColor);
        tmp19 = undefined;
        if (normal) {
          ({ tabBarItemTitleFontColor, tabBarItemIconColor } = normal);
          obj18 = {};
          tmp20 = normal;
          obj19 = {};
          tmp21 = obj19;
          arraySpreadResult6 = HermesBuiltin.arraySpread(obj19, HermesBuiltin.arraySpread(obj18, normal, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
          obj19.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor);
          obj19.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor);
          tmp19 = obj19;
        }
        obj17.normal = tmp19;
        tmp23 = undefined;
        if (selected) {
          ({ tabBarItemTitleFontColor: tabBarItemTitleFontColor2, tabBarItemIconColor: tabBarItemIconColor2 } = selected);
          obj20 = {};
          tmp24 = selected;
          obj21 = {};
          tmp25 = obj21;
          arraySpreadResult7 = HermesBuiltin.arraySpread(obj21, HermesBuiltin.arraySpread(obj20, selected, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
          obj21.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor2);
          obj21.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor2);
          tmp23 = obj21;
        }
        obj17.selected = tmp23;
        tmp27 = undefined;
        if (focused) {
          ({ tabBarItemTitleFontColor: tabBarItemTitleFontColor3, tabBarItemIconColor: tabBarItemIconColor3 } = focused);
          obj22 = {};
          tmp28 = focused;
          obj23 = {};
          tmp29 = obj23;
          arraySpreadResult8 = HermesBuiltin.arraySpread(obj23, HermesBuiltin.arraySpread(obj22, focused, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
          obj23.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor3);
          obj23.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor3);
          tmp27 = obj23;
        }
        obj17.focused = tmp27;
        tmp31 = undefined;
        if (disabled) {
          ({ tabBarItemTitleFontColor: tabBarItemTitleFontColor4, tabBarItemIconColor: tabBarItemIconColor4 } = disabled);
          obj24 = {};
          tmp32 = disabled;
          obj25 = {};
          tmp33 = obj25;
          arraySpreadResult9 = HermesBuiltin.arraySpread(obj25, HermesBuiltin.arraySpread(obj24, disabled, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
          obj25.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor4);
          obj25.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor4);
          tmp31 = obj25;
        }
        obj17.disabled = tmp31;
        obj17.tabBarItemActiveIndicatorColor = obj6.processColor(tabBarItemActiveIndicatorColor);
        StringResult = undefined;
        if (tabBarItemTitleFontWeight < undefined) {
          tmp36 = globalThis;
          _String = String;
          StringResult = String(tabBarItemTitleFontWeight);
        }
        obj17.tabBarItemTitleFontWeight = StringResult;
        obj17.tabBarItemBadgeBackgroundColor = obj6.processColor(tabBarItemBadgeBackgroundColor);
        obj17.tabBarItemBadgeTextColor = obj6.processColor(tabBarItemBadgeTextColor);
        tmp15 = obj17;
      }
      obj15.standardAppearance = tmp15;
      obj15.children = children;
      return jsx(_default2, obj15);
    }
  }
  closure_3 = require(dependencyMap[3]);
  closure_4 = require(dependencyMap[4]);
  closure_5 = require(dependencyMap[5]);
  closure_6 = TabsScreen;
  const StyleSheet = _module1.StyleSheet;
  closure_7 = StyleSheet.create({ fillParent: { position: "absolute", flex: 1, width: "100%", height: "100%" } });
}
