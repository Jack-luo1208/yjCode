module.exports = function f817(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_7(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_3 = function _react() {

  return closure_0;

};
  return value;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_7 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_9 = function Badge() {
  var arg0;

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

};
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "Badge", obj);
  closure_5 = require(816);
  closure_6 = require(633);
  closure_8 = closure_4().Platform.OS !== "web";
  const StyleSheet = closure_4().StyleSheet;
  closure_10 = StyleSheet.create({ container: { alignSelf: "flex-end", textAlign: "center", paddingHorizontal: 4, overflow: "hidden" } });
}
