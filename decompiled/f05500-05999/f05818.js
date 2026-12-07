function TabsScreen(arg0) {
  let android;
  let children;
  let disabled;
  let focused;
  let ios;
  let normal;
  let onDidAppear;
  let onDidDisappear;
  let onWillAppear;
  let onWillDisappear;
  let selected;
  let style;
  let tabBarBackgroundColor;
  let tabBarItemActiveIndicatorColor;
  let tabBarItemBadgeBackgroundColor;
  let tabBarItemBadgeTextColor;
  let tabBarItemIconColor;
  let tabBarItemIconColor2;
  let tabBarItemIconColor3;
  let tabBarItemIconColor4;
  let tabBarItemRippleColor;
  let tabBarItemTitleFontColor;
  let tabBarItemTitleFontColor2;
  let tabBarItemTitleFontColor3;
  let tabBarItemTitleFontColor4;
  let tabBarItemTitleFontWeight;
  ({ android, ios } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ android: 0, ios: 0 }));
  const _default = closure_1_0.default;
  const ref = _default.useRef(null);
  ({ onDidAppear, onDidDisappear, onWillAppear, onWillDisappear, children, style } = arraySpreadResult);
  const arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ onDidAppear: 0, onDidDisappear: 0, onWillAppear: 0, onWillDisappear: 0, children: 0, style: 0 }));
  const obj = { componentNodeRef: ref, onDidAppear, onDidDisappear, onWillAppear, onWillDisappear, screenKey: arraySpreadResult1.screenKey };
  let icon;
  const lifecycleCallbacks = closure_1_3.useTabsScreen(obj).lifecycleCallbacks;
  if (android != null) {
    icon = android.icon;
  }
  let selectedIcon;
  if (android != null) {
    selectedIcon = android.selectedIcon;
  }
  const result = closure_1_4.parseAndroidIconToNativeProps(icon);
  const result1 = closure_1_4.parseAndroidIconToNativeProps(selectedIcon);
  const obj1 = { imageIconResource: result.imageIconResource, drawableIconResourceName: result.drawableIconResourceName, iconTinting: null, selectedImageIconResource: null, selectedDrawableIconResourceName: null, selectedIconTinting: null };
  let tinting;
  if (icon != null) {
    tinting = icon.tinting;
  }
  obj1.iconTinting = tinting;
  ({ imageIconResource: obj2.selectedImageIconResource, drawableIconResourceName: obj2.selectedDrawableIconResourceName } = result1);
  let tinting1;
  if (selectedIcon != null) {
    tinting1 = selectedIcon.tinting;
  }
  obj1.selectedIconTinting = tinting1;
  const obj15 = { collapsable: false, style: null, ref };
  const items = [, ];
  items[0] = style;
  items[1] = closure_1_7.fillParent;
  obj15.style = items;
  const jsx = closure_1_5.jsx;
  const _default2 = closure_1_2.default;
  HermesBuiltin.arraySpread(obj15, lifecycleCallbacks);
  HermesBuiltin.arraySpread(obj15, obj1);
  HermesBuiltin.arraySpread(obj15, arraySpreadResult1);
  let standardAppearance;
  if (android != null) {
    standardAppearance = android.standardAppearance;
  }
  let tmp15;
  if (standardAppearance) {
    ({ normal, selected, focused, disabled, tabBarItemTitleFontWeight, tabBarBackgroundColor, tabBarItemRippleColor, tabBarItemActiveIndicatorColor, tabBarItemBadgeBackgroundColor, tabBarItemBadgeTextColor } = standardAppearance);
    const obj17 = {};
    const obj16 = {};
    HermesBuiltin.arraySpread(obj17, HermesBuiltin.arraySpread(obj16, standardAppearance, Object.assign({ tabBarBackgroundColor: 0, tabBarItemRippleColor: 0, normal: 0, selected: 0, focused: 0, disabled: 0, tabBarItemActiveIndicatorColor: 0, tabBarItemTitleFontWeight: 0, tabBarItemBadgeBackgroundColor: 0, tabBarItemBadgeTextColor: 0 })));
    const obj6 = closure_1_1;
    obj17.tabBarBackgroundColor = closure_1_1.processColor(tabBarBackgroundColor);
    obj17.tabBarItemRippleColor = closure_1_1.processColor(tabBarItemRippleColor);
    let tmp19;
    if (normal) {
      ({ tabBarItemTitleFontColor, tabBarItemIconColor } = normal);
      const obj19 = {};
      const obj18 = {};
      HermesBuiltin.arraySpread(obj19, HermesBuiltin.arraySpread(obj18, normal, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
      obj19.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor);
      obj19.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor);
      tmp19 = obj19;
    }
    obj17.normal = tmp19;
    let tmp23;
    if (selected) {
      ({ tabBarItemTitleFontColor: tabBarItemTitleFontColor2, tabBarItemIconColor: tabBarItemIconColor2 } = selected);
      const obj21 = {};
      const obj20 = {};
      HermesBuiltin.arraySpread(obj21, HermesBuiltin.arraySpread(obj20, selected, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
      obj21.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor2);
      obj21.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor2);
      tmp23 = obj21;
    }
    obj17.selected = tmp23;
    let tmp27;
    if (focused) {
      ({ tabBarItemTitleFontColor: tabBarItemTitleFontColor3, tabBarItemIconColor: tabBarItemIconColor3 } = focused);
      const obj23 = {};
      const obj22 = {};
      HermesBuiltin.arraySpread(obj23, HermesBuiltin.arraySpread(obj22, focused, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
      obj23.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor3);
      obj23.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor3);
      tmp27 = obj23;
    }
    obj17.focused = tmp27;
    let tmp31;
    if (disabled) {
      ({ tabBarItemTitleFontColor: tabBarItemTitleFontColor4, tabBarItemIconColor: tabBarItemIconColor4 } = disabled);
      const obj25 = {};
      const obj24 = {};
      HermesBuiltin.arraySpread(obj25, HermesBuiltin.arraySpread(obj24, disabled, Object.assign({ tabBarItemTitleFontColor: 0, tabBarItemIconColor: 0 })));
      obj25.tabBarItemTitleFontColor = obj6.processColor(tabBarItemTitleFontColor4);
      obj25.tabBarItemIconColor = obj6.processColor(tabBarItemIconColor4);
      tmp31 = obj25;
    }
    obj17.disabled = tmp31;
    obj17.tabBarItemActiveIndicatorColor = obj6.processColor(tabBarItemActiveIndicatorColor);
    let StringResult;
    if (tabBarItemTitleFontWeight < undefined) {
      const _String = String;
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
