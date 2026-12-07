module.exports = function f823(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F5891 */ };
  closure_3 = function _react() { /* body not rendered: F5892 */ };
  closure_4 = function _reactnative() { /* body not rendered: F5893 */ };
  closure_6 = function _getRequireWildcardCache() { /* body not rendered: F5894 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F5896 */ } };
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
      state = obj.useState(function() { /* body not rendered: F9066 */ });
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
  closure_13 = function HoverEffect() { /* body not rendered: F5897 */ };
}
