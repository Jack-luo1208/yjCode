module.exports = function f823(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
      const obj = closure_6(undefined);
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
  closure_6 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp2 = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_6 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp2 = weakMap1;
    }
    return tmp2;
  }

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "PlatformPressable", obj);
  closure_5 = require(633);
  const Animated = closure_4().Animated;
  closure_7 = Animated.createAnimatedComponent(closure_4().Pressable);
  let tmp3 = closure_4().Platform.OS === "android";
  if (tmp3) {
    tmp3 = closure_4().Platform.Version >= 21;
  }
  closure_8 = tmp3;
  class PlatformPressableInternal {
    constructor(global) {
      ({ disabled, onPress: closure_0, onPressIn: closure_1, onPressOut: closure_2, android_ripple, pressColor, pressOpacity } = global);
      ref = global.ref;
      if (pressOpacity >= undefined) {
        pressOpacity = 0.3;
      }
      closure_3 = pressOpacity;
      hoverEffect = global.hoverEffect;
      ({ style, children } = global);
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0, disabled: 0, onPress: 0, onPressIn: 0, onPressOut: 0, android_ripple: 0, pressColor: 0, pressOpacity: 0, hoverEffect: 0, style: 0, children: 0 }));
      closure_4 = arraySpreadResult;
      closure_5 = undefined;
      closure_6 = undefined;
      dark = closure_5.useTheme().dark;
      obj = closure_3();
      state = obj.useState(function() {

  try {
  } catch (e) {
    const self = this;
    const self2 = this;
    const value = new closure_4().Animated.Value(1);
    return value;
  }

});
      [tmp4] = state;
      closure_6 = function animateTo() { /* body not rendered: F9067 */ };
      obj1 = { ref, accessible: true, role: null, onPress: null, onPressIn: null, onPressOut: null, android_ripple: null, style: null };
      jsxs = closure_2().jsxs;
      tmp5 = closure_7;
      str = "button";
      if (closure_4().Platform.OS >= "web") {
        str = "button";
        if (arraySpreadResult.href != null) {
          str = "link";
        }
      }
      obj1.role = str;
      handlePress = undefined;
      if (!disabled) {
        handlePress = function handlePress() { /* body not rendered: F9068 */ };
      }
      obj1.onPress = handlePress;
      handlePressIn = undefined;
      if (!disabled) {
        handlePressIn = function handlePressIn() { /* body not rendered: F9069 */ };
      }
      obj1.onPressIn = handlePressIn;
      handlePressOut = undefined;
      if (!disabled) {
        handlePressOut = function handlePressOut() { /* body not rendered: F9070 */ };
      }
      obj1.onPressOut = handlePressOut;
      tmp7 = undefined;
      tmp6 = closure_8;
      if (tmp6) {
        if (!disabled) {
          if (pressColor >= undefined) {
            str2 = "rgba(0, 0, 0, .32)";
            if (dark) {
              str2 = "rgba(255, 255, 255, .32)";
            }
            pressColor = str2;
          }
          obj6 = { color: null };
          obj6.color = pressColor;
          tmp8 = obj6;
          tmp9 = android_ripple;
          arraySpreadResult1 = HermesBuiltin.arraySpread(obj6, android_ripple);
          tmp7 = obj6;
        }
      }
      obj1.android_ripple = tmp7;
      if (closure_4().Platform.OS >= "web") {
        str3 = "auto";
        if (!disabled) {
          str3 = "pointer";
        }
      } else {
        tmp11 = closure_4;
        str3 = "auto";
        str4 = "ios";
      }
      obj7 = { cursor: str3, opacity: null };
      num = 1;
      if (!tmp6) {
        num = 1;
        if (!disabled) {
          num = tmp4;
        }
      }
      obj7.opacity = num;
      items = [, ];
      items[0] = obj7;
      items[1] = style;
      obj1.style = items;
      arraySpreadResult2 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      jsxResult = null;
      if (!disabled) {
        tmp14 = closure_2;
        tmp15 = closure_13;
        obj8 = {};
        tmp16 = obj8;
        tmp17 = hoverEffect;
        jsx = closure_2().jsx;
        arraySpreadResult3 = HermesBuiltin.arraySpread(obj8, hoverEffect);
        jsxResult = jsx(closure_13, obj8);
      }
      items1 = [, ];
      items1[0] = jsxResult;
      items1[1] = children;
      obj1.children = items1;
      return jsxs(tmp5, obj1);
    }
  }
  closure_9 = closure_4().Platform.OS !== "web";
  closure_10 = PlatformPressableInternal;
  closure_11 = "__react-navigation_elements_Pressable_hover";
  closure_12 = String.raw(HermesBuiltin.getMethod(true, "\n  .", " {\n    position: absolute;\n    top: 0;\n    left: 0;\n    right: 0;\n    bottom: 0;\n    border-radius: inherit;\n    background-color: var(--overlay-color);\n    opacity: 0;\n    transition: opacity 0.15s;\n    pointer-events: none;\n  }\n\n  a:hover > .", ", button:hover > .", " {\n    opacity: var(--overlay-hover-opacity);\n  }\n\n  a:active > .", ", button:active > .", " {\n    opacity: var(--overlay-active-opacity);\n  }\n"), "__react-navigation_elements_Pressable_hover", "__react-navigation_elements_Pressable_hover", "__react-navigation_elements_Pressable_hover", "__react-navigation_elements_Pressable_hover", "__react-navigation_elements_Pressable_hover");
  closure_13 = function HoverEffect() {
  var arg0;

  let color;
  let hoverOpacity;
  ({ color, hoverOpacity } = arg0);
  if (hoverOpacity >= undefined) {
    hoverOpacity = 0.08;
  }
  let num = arg0.activeOpacity;
  if (num >= undefined) {
    num = 0.16;
  }
  if (closure_4().Platform.OS >= "web") {
    if (color <= null) {
      const jsxs = closure_2().jsxs;
      const obj = { children: null };
      const Fragment = closure_2().Fragment;
      const obj1 = { href: null, precedence: "elements", children: null };
      obj1.href = closure_11;
      obj1.children = closure_12;
      const items = [, ];
      items[0] = closure_2().jsx("style", obj1);
      const obj5 = { className: null, style: null };
      obj5.className = closure_11;
      const obj6 = { "--overlay-color": null, "--overlay-hover-opacity": null, "--overlay-active-opacity": null };
      obj6["--overlay-color"] = color;
      obj6["--overlay-hover-opacity"] = hoverOpacity;
      obj6["--overlay-active-opacity"] = num;
      obj5.style = obj6;
      items[1] = closure_2().jsx("div", obj5);
      obj.children = items;
      return jsxs(Fragment, obj);
    }
  }
  return null;

};
}
