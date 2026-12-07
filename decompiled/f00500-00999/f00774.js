function f774(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F5743 */ } };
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
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  const _module1 = require(dependencyMap[3]);
  closure_3 = _module1;
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_4 = tmp6;
  class SearchBar {
    constructor(arg0) {
      _default = closure_0.default;
      ref1 = _default.useRef(null);
      closure_0 = ref1;
      _default2 = closure_0.default;
      imperativeHandle = _default2.useImperativeHandle(global.ref, function() { /* body not rendered: F9023 */ });
      _default3 = closure_0.default;
      items = [];
      items[0] = ref1;
      closure_1 = _default3.useCallback(() => { /* body not rendered: F9024 */ }, items);
      obj = closure_1;
      if (closure_1.isSearchBarAvailableForCurrentPlatform) {
        ({ ref, obscureBackground, hideNavigationBar, onFocus, onBlur, onSearchButtonPress, onCancelButtonPress, onChangeText } = global);
        obj1 = {};
        tmp7 = global;
        tmp8 = closure_5;
        tmp9 = closure_4;
        obj4 = { ref: null };
        obj4.ref = ref1;
        tmp10 = obj4;
        jsx = closure_5.jsx;
        _default4 = closure_4.default;
        arraySpreadResult = HermesBuiltin.arraySpread(obj4, HermesBuiltin.arraySpread(obj1, global, Object.assign({ obscureBackground: 0, hideNavigationBar: 0, onFocus: 0, onBlur: 0, onSearchButtonPress: 0, onCancelButtonPress: 0, onChangeText: 0, ref: 0 })));
        obj4.obscureBackground = obj.parseBooleanToOptionalBooleanNativeProp(obscureBackground);
        obj4.hideNavigationBar = obj.parseBooleanToOptionalBooleanNativeProp(hideNavigationBar);
        obj4.onSearchFocus = onFocus;
        obj4.onSearchBlur = onBlur;
        obj4.onSearchButtonPress = onSearchButtonPress;
        obj4.onCancelButtonPress = onCancelButtonPress;
        obj4.onChangeText = onChangeText;
        return jsx(_default4, obj4);
      } else {
        tmp4 = globalThis;
        _console = console;
        str = "Importing SearchBar is only valid on iOS and Android devices.";
        warnResult = console.warn("Importing SearchBar is only valid on iOS and Android devices.");
        tmp6 = closure_2;
        return closure_2.View;
      }
    }
  }
  closure_5 = require(dependencyMap[4]);
  closure_6 = SearchBar;
}
