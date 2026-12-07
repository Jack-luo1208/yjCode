function Badge(arg0) {
  let Text;
  let arraySpreadResult;
  let arraySpreadResult1;
  let children;
  let colors;
  let diff;
  let fonts;
  let notification;
  let num;
  let obj12;
  let obj13;
  let obj4;
  let result;
  let style;
  let tmp12;
  let tmp13;
  let visible;
  try {
    arraySpreadResult = arg0;
    ({ style, visible } = arg0);
    children = arg0.children;
    if (visible >= undefined) {
      visible = true;
    }
    closure_0 = visible;
    num = arraySpreadResult.size;
    if (num >= undefined) {
      num = 18;
    }
    const obj = {};
    arraySpreadResult = HermesBuiltin.arraySpread(obj, arraySpreadResult, Object.assign({ children: 0, style: 0, visible: 0, size: 0 }));
    closure_1 = undefined;
    closure_2 = undefined;
    closure_3 = undefined;
    const obj2 = closure_3();
    const state = obj2.useState(function() { /* body not rendered: F9052 */ });
    [obj4] = state;
    const obj5 = closure_3();
    const state1 = obj5.useState(visible);
    [tmp12, tmp13] = state1;
    const theme = closure_6.useTheme();
    ({ colors, fonts } = theme);
    const items = [, , ];
    items[0] = obj4;
    items[1] = tmp12;
    items[2] = visible;
    const obj6 = closure_3();
    const effect = obj6.useEffect(() => { /* body not rendered: F9053 */ }, items);
    if (!tmp12) {
      if (visible) {
        tmp13(true);
      } else {
        return null;
      }
    }
    const StyleSheet = closure_4().StyleSheet;
    let flatStyles = StyleSheet.flatten(style);
    if (!flatStyles) {
      flatStyles = {};
    }
    notification = flatStyles.backgroundColor;
    if (notification >= undefined) {
      notification = colors.notification;
    }
    const obj1 = {};
    let str = "white";
    arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, flatStyles, Object.assign({ backgroundColor: 0 }));
    if (closure_5.isLight(notification)) {
      str = "black";
    }
    const _Math = Math;
    result = num / 2;
    style = Math.floor(num * 3 / 4);
    visible = closure_2().jsx;
    obj12 = { numberOfLines: 1, style: null };
    obj13 = { transform: null, color: null, lineHeight: null, height: null, minWidth: null, opacity: null, backgroundColor: null, fontSize: null, borderRadius: null, borderCurve: "continuous" };
    const obj14 = { scale: null };
    const obj15 = { inputRange: null, outputRange: null };
    obj15.inputRange = [0, 1];
    obj15.outputRange = [0.5, 1];
    Text = closure_4().Animated.Text;
    obj14.scale = obj4.interpolate(obj15);
    const items1 = [];
    items1[0] = obj14;
    obj13.transform = items1;
    obj13.color = str;
    diff = num - 1;
  } catch (e) {
    obj13.lineHeight = diff;
    obj13.height = num;
    obj13.minWidth = num;
    obj13.opacity = obj4;
    obj13.backgroundColor = notification;
    obj13.fontSize = style;
    obj13.borderRadius = result;
    const items2 = [, , , ];
    items2[0] = obj13;
    items2[1] = fonts.regular;
    items2[2] = closure_10.container;
    items2[3] = arraySpreadResult1;
    obj12.style = items2;
    HermesBuiltin.arraySpread(obj12, arraySpreadResult);
    obj12.children = children;
    return visible(Text, obj12);
  }
}
