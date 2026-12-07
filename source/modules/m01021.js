module.exports = function f1023(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function shouldUseTransition() { /* body not rendered: F6792 */ };
  closure_6 = function RoutingQueueDrainer() {
  var arg0;

  const processIntent = arg0.processIntent;
  closure_0 = processIntent;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  const obj = closure_2();
  const useResult = obj.use(closure_3.PendingIntentsContext);
  closure_1 = useResult;
  const obj2 = closure_2();
  const useResult1 = obj2.use(closure_3.RoutingQueueApiContext);
  const dequeue = useResult1.dequeue;
  closure_2 = dequeue;
  const startTransition = useResult1.startTransition;
  closure_3 = startTransition;
  const transitionMode = useResult1.transitionMode;
  closure_4 = transitionMode;
  const obj3 = closure_2();
  closure_5 = obj3.useRef(undefined);
  const items = [, , , , ];
  items[0] = dequeue;
  items[1] = useResult;
  items[2] = processIntent;
  items[3] = startTransition;
  items[4] = transitionMode;
  const obj4 = closure_2();
  const effect = obj4.useEffect(function() {

  const obj = closure_1;
  if (closure_1.length < 0) {
    if (closure_5.current < obj) {
      closure_5.current = obj;
      closure_2(obj);
      let flag = false;
      if (closure_4 < "never") {
        flag = false;
        if (!obj.some(() => { /* body not rendered: F9542 */ })) {
          flag = true;
          if (tmp3 < "always") {
            flag = obj.every(() => { /* body not rendered: F9543 */ });
          }
        }
      }
      closure_0 = flag;
      function process() { /* body not rendered: F10817 */ }
      if (flag) {
        closure_3(process);
      } else {
        process();
      }
    }
  }

}, items);
  return null;

};
  const obj = {};
  Object.defineProperty(obj, "RoutingQueueDrainer", { get: function RoutingQueueDrainer() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "shouldUseTransition", { get: function shouldUseTransition() {

  return closure_5;

}, set: undefined });
  for (const key10021 in obj) {
    let tmp2 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_3 = require(689);
}
