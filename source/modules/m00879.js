module.exports = function f881(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_5(undefined);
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
  closure_2 = function _react() {

  return closure_0;

};
  return value;

};
  closure_5 = function _getRequireWildcardCache() {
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
    closure_5 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_6 = function useFocusEffect() {
  var arg0, arg1;

  closure_129_0 = arg0;
  const optionalNavigation = closure_3.useOptionalNavigation();
  closure_129_1 = optionalNavigation;
  const navigation = closure_4.useNavigation();
  closure_129_2 = navigation;
  if (arg1 < undefined) {
    const _console = console;
    console.error("You passed a second argument to 'useFocusEffect', but it only accepts one argument. If you want to pass a dependency array, you can use 'React.useCallback':\n\nuseFocusEffect(\n  React.useCallback(() => {\n    // Your code here\n  }, [depA, depB])\n);\n\nSee usage guide: https://docs.expo.dev/router/reference/focus-handling/#pass-dependencies-to-usefocuseffect");
  }
  const items = [, , ];
  items[0] = arg0;
  items[1] = navigation;
  items[2] = optionalNavigation;
  const obj = closure_2();
  const effect = obj.useEffect(() => {

  const obj = closure_2;
  if (obj) {
    const tmp = closure_1;
    if (tmp) {
      closure_0 = false;
      closure_2 = function callback() { /* body not rendered: F10734 */ };
      if (obj.isFocused()) {
        let tmp4;
        const tmp3 = closure_0();
        if (tmp3 >= undefined) {
          tmp4 = tmp3;
        }
        closure_1 = tmp4;
        closure_0 = true;
      }
      closure_3 = obj.addListener("focus", () => { /* body not rendered: F10735 */ });
      closure_4 = obj.addListener("blur", function() {

  if (closure_1 < undefined) {
    closure_1();
  }
  closure_1 = undefined;
  closure_0 = false;

});
      return function() {

  if (closure_1 < undefined) {
    closure_1();
  }
  closure_3();
  closure_4();

};
    }
  }

}, items);

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "useFocusEffect", obj);
  closure_3 = require(880);
  closure_4 = require(881);
}
