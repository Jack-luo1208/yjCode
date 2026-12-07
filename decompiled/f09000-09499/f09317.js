function f9317(arg0, arg1) {
  let bottomItem;
  let tabBarIcon;
  let tabBarLabel;
  closure_0 = arg0;
  const tmp = arg1 === closure_0.index;
  closure_1 = tmp;
  const tmp2 = closure_1[arg0.key];
  const options = tmp2.options;
  if (typeof options.tabBarLabel === "function") {
    tabBarLabel = options.tabBarLabel;
  } else {
    const obj1 = { label: null, title: null };
    ({ tabBarLabel: obj4.label, title: obj4.title } = options);
    tabBarLabel = closure_1_5.getLabel(obj1, arg0.name);
  }
  let prop;
  if (options.tabBarAccessibilityLabel < undefined) {
    prop = options.tabBarAccessibilityLabel;
  }
  function onPress() { /* body not rendered: F10765 */ }
  function onLongPress() { /* body not rendered: F10766 */ }
  const obj = { route: arg0, navigation: tmp2.navigation, children: null };
  const jsx = closure_1_2().jsx;
  const NavigationProvider = closure_1_6.NavigationProvider;
  const obj5 = { href: null, route: null, descriptor: null, focused: null, horizontal: null, compact: null, sidebar: null, variant: null, onPress: null, onLongPress: null, accessibilityLabel: null, testID: null, allowFontScaling: null, activeTintColor: null, inactiveTintColor: null, activeBackgroundColor: null, inactiveBackgroundColor: null, button: null, icon: null, badge: null, badgeStyle: null, label: null, showLabel: null, labelStyle: null, iconStyle: null, style: null };
  const jsx2 = closure_1_2().jsx;
  const BottomTabItem = closure_1_9.BottomTabItem;
  obj5.href = closure_6(arg0.name, arg0.params);
  obj5.route = arg0;
  obj5.descriptor = tmp2;
  obj5.focused = tmp;
  obj5.horizontal = closure_21;
  obj5.compact = closure_22;
  obj5.sidebar = closure_23;
  obj5.variant = closure_9;
  obj5.onPress = onPress;
  obj5.onLongPress = onLongPress;
  obj5.accessibilityLabel = prop;
  ({ tabBarButtonTestID: obj2.testID, tabBarAllowFontScaling: obj2.allowFontScaling } = options);
  obj5.activeTintColor = closure_11;
  obj5.inactiveTintColor = closure_12;
  obj5.activeBackgroundColor = closure_13;
  obj5.inactiveBackgroundColor = closure_14;
  ({ tabBarButton: obj2.button, tabBarIcon } = options);
  const tmp4 = closure_21;
  const tmp5 = closure_23;
  const tmp6 = closure_9;
  if (tabBarIcon > null) {
    tabBarIcon = () => { /* body not rendered: F10767 */ };
  }
  obj5.icon = tabBarIcon;
  ({ tabBarBadge: obj2.badge, tabBarBadgeStyle: obj2.badgeStyle } = options);
  obj5.label = tabBarLabel;
  obj5.showLabel = closure_7;
  ({ tabBarLabelStyle: obj2.labelStyle, tabBarIconStyle: obj2.iconStyle } = options);
  if (tmp5) {
    let result;
    if (tmp4) {
      let num2 = 1;
      if (tmp6 >= "material") {
        num2 = 0;
      }
      result = num2;
    } else {
      result = closure_24 / 2;
    }
    const obj6 = { marginVertical: null };
    obj6.marginVertical = result;
    bottomItem = obj6;
  } else {
    bottomItem = closure_1_21.bottomItem;
  }
  const items = [, ];
  items[0] = bottomItem;
  items[1] = options.tabBarItemStyle;
  obj5.style = items;
  obj.children = jsx2(BottomTabItem, obj5);
  return jsx(NavigationProvider, obj, arg0.name);
}
