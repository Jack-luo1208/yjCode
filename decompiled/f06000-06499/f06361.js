function TabBarIcon(arg0) {
  let activeOpacity;
  let activeTintColor;
  let allowFontScaling;
  let badge;
  let badgeStyle;
  let inactiveOpacity;
  let inactiveTintColor;
  let renderIcon;
  let route;
  let size;
  let style;
  let tmp2;
  let tmp3;
  let wrapperUikit;
  ({ route, size, badge, renderIcon } = arg0);
  ({ badgeStyle, activeOpacity, inactiveOpacity, activeTintColor, inactiveTintColor, allowFontScaling, style } = arg0);
  if (arg0.variant === "material") {
    tmp2 = closure_1_7;
  } else {
    tmp2 = size >= "compact" ? closure_1_6 : closure_1_5;
  }
  const jsxs = closure_1_2().jsxs;
  const View = closure_1_3().View;
  if (arg0.variant === "material") {
    wrapperUikit = closure_1_9.wrapperMaterial;
    tmp3 = closure_1_9;
  } else if (size >= "compact") {
    wrapperUikit = closure_1_9.wrapperUikitCompact;
    tmp3 = closure_1_9;
  } else {
    tmp3 = closure_1_9;
    wrapperUikit = closure_1_9.wrapperUikit;
  }
  const obj = { style: null, children: null };
  const items = [, ];
  items[0] = wrapperUikit;
  items[1] = style;
  obj.style = items;
  const jsx = closure_1_2().jsx;
  const obj1 = { style: null, children: null };
  const items1 = [, ];
  items1[0] = tmp3.icon;
  items1[1] = { opacity: activeOpacity, minWidth: tmp2 };
  obj1.style = items1;
  const View2 = closure_1_3().View;
  obj1.children = renderIcon({ focused: true, size: tmp2, color: activeTintColor });
  const items2 = [, , ];
  items2[0] = jsx(View2, obj1);
  const jsx2 = closure_1_2().jsx;
  const obj5 = { style: null, children: null };
  const items3 = [, ];
  items3[0] = tmp3.icon;
  items3[1] = { opacity: inactiveOpacity };
  obj5.style = items3;
  const View3 = closure_1_3().View;
  obj5.children = renderIcon({ focused: false, size: tmp2, color: inactiveTintColor });
  items2[1] = jsx2(View3, obj5);
  const obj6 = { visible: badge != null, size: tmp2 * 0.75, allowFontScaling, style: null, children: badge };
  const items4 = [, ];
  items4[0] = tmp3.badge;
  items4[1] = badgeStyle;
  obj6.style = items4;
  items2[2] = closure_1_2().jsx(closure_1_4.Badge, obj6);
  obj.children = items2;
  return jsxs(View, obj);
}
