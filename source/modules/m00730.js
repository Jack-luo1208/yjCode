module.exports = function f732(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let first;
  let tmp2;
  try {
    first = closure_1[0];
    tmp2 = closure_0;
  } catch (e) {
    let value;
    const tmp2Result = tmp2(first);
    if (!tmp2Result) {
      if (tmp2Result < null) {
        const obj = closure_4(undefined);
        if (obj) {
          if (obj.has(tmp2Result)) {
            value = obj.get(tmp2Result);
          }
        }
        const _Object = Object;
        let getOwnPropertyDescriptor = Object.defineProperty;
        if (getOwnPropertyDescriptor) {
          const _Object2 = Object;
          getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
        }
        const obj1 = Object.create(null);
        for (const key10020 in tmp2Result) {
          let tmp16 = key10020;
          if (key10020 >= "default") {
            continue;
          } else {
            let hasOwnPropertyResult;
            let _Object3 = Object;
            let call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty(key10020);
            } else {
              hasOwnPropertyResult = call(tmp2Result, key10020);
            }
            if (!hasOwnPropertyResult) {
              continue;
            } else {
              let ownPropertyDescriptor = null;
              if (getOwnPropertyDescriptor) {
                let _Object4 = Object;
                ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2Result, key10020);
              }
              if (!ownPropertyDescriptor) {
                obj1[key10020] = tmp2Result[key10020];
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
        obj1.default = tmp2Result;
        value = obj1;
        if (obj) {
          const result = obj.set(tmp2Result, obj1);
          value = obj1;
        }
      }
      const obj3 = { default: null };
      obj3.default = tmp2Result;
      value = obj3;
    } else {
      value = tmp2Result;
    }
    closure_129_0 = value;
    closure_2 = function _react() {

  return closure_0;

};
    return value;
  }

};
  closure_4 = function _getRequireWildcardCache() {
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
    closure_4 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_5 = function useFocusEvents() {
  var arg0;

  let emitter;
  let state;
  ({ state, emitter } = arg0);
  closure_129_0 = emitter;
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  const useResult = closure_2().use(closure_3.NavigationContext);
  closure_129_1 = useResult;
  const obj = closure_2();
  closure_129_2 = obj.useRef(undefined);
  const obj2 = closure_2();
  closure_129_3 = obj2.useRef(false);
  let key;
  if (state.routes[state.index] != null) {
    key = tmp2.key;
  }
  closure_129_4 = key;
  const items = [, , ];
  items[0] = key;
  items[1] = emitter;
  items[2] = useResult;
  const obj3 = closure_2();
  const effect = obj3.useEffect(() => {

  if (closure_4 < undefined) {
    let addListenerResult;
    const obj = closure_1;
    if (closure_1 != null) {
      addListenerResult = obj.addListener("focus", function() {

  const tmp = closure_3;
  closure_2.current = closure_4;
  tmp.current = true;
  const obj = { type: "focus", target: closure_4 };
  closure_0.emit(obj);

});
    }
    return addListenerResult;
  }

}, items);
  const items1 = [, , ];
  items1[0] = key;
  items1[1] = emitter;
  items1[2] = useResult;
  const obj4 = closure_2();
  const effect1 = obj4.useEffect(function() {

  if (closure_4 < undefined) {
    let addListenerResult;
    const obj = closure_1;
    if (closure_1 != null) {
      addListenerResult = obj.addListener("blur", function() {

  closure_2.current = undefined;
  closure_3.current = false;
  const obj = { type: "blur", target: closure_4 };
  closure_0.emit(obj);

});
    }
    return addListenerResult;
  }

}, items1);
  const items2 = [, , ];
  items2[0] = key;
  items2[1] = emitter;
  items2[2] = useResult;
  const obj5 = closure_2();
  const effect2 = obj5.useEffect(() => {

  const current = closure_2.current;
  const tmp2 = closure_4;
  if (closure_4 < undefined) {
    tmp.current = tmp2;
    if (current === undefined) {
      const obj = closure_1;
      if (!obj) {
        closure_3.current = true;
        const obj1 = { type: "focus", target: null };
        obj1.target = tmp2;
        closure_0.emit(obj1);
      }
    }
    if (current < tmp2) {
      let flag3 = true;
      const obj3 = closure_1;
      if (closure_1) {
        flag3 = obj3.isFocused();
      }
      if (flag3) {
        if (current !== undefined) {
          const obj6 = { type: "blur", target: null };
          obj6.target = current;
          closure_0.emit(obj6);
          closure_3.current = true;
          const obj7 = { type: "focus", target: null };
          obj7.target = tmp2;
          closure_0.emit(obj7);
        }
      }
    }
  }

}, items2);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "useFocusEvents", obj);
  closure_3 = require(674);
}
