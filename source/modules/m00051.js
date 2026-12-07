module.exports = function f53(global, require, importDefault, importAll, module, exports, dependencyMap) {
  class Component {
    constructor(global, require, importDefault) {
      tmp = importDefault;
      this.props = global;
      this.context = require;
      this.refs = closure_1_10;
      if (!importDefault) {
        tmp = closure_1_8;
      }
      this.updater = tmp;
      return;
    }
    setState(global, require) {
      if (typeof global !== "object") {
        if (typeof global !== "function") {
          tmp3 = null;
          if (null <= global) {
            tmp2 = globalThis;
            _Error = Error;
            str = "takes an object of state variables to update or a function which returns an object of state variables.";
            throw Error("takes an object of state variables to update or a function which returns an object of state variables.");
          }
        }
      }
      updater = this.updater;
      enqueueSetStateResult = updater.enqueueSetState(this, global, require, "setState");
      return;
    }
    forceUpdate(global) {
      updater = this.updater;
      enqueueForceUpdateResult = updater.enqueueForceUpdate(this, global, "forceUpdate");
      return;
    }
  }
  class ComponentDummy {
    constructor() {
      return;
    }
  }
  class PureComponent {
    constructor(global, require, importDefault) {
      tmp = importDefault;
      this.props = global;
      this.context = require;
      this.refs = closure_1_10;
      if (!importDefault) {
        tmp = closure_1_8;
      }
      this.updater = tmp;
      return;
    }
  }
  closure_12 = function noop() { /* body not rendered: F1609 */ };
  closure_16 = function mapIntoArray() {
  var arg0, arg1, arg2, arg3, arg4;

  let tmp2;
  if (typeof arg0 === "undefined") {
    tmp2 = null;
  } else {
    tmp2 = arg0;
  }
  let flag = true;
  if (null !== tmp2) {
    if ("bigint" < typeof arg0) {
      if ("string" < typeof arg0) {
        if ("number" < typeof arg0) {
          flag = false;
          if ("object" >= typeof arg0) {
            const $$typeof = tmp2.$$typeof;
            flag = true;
            if (closure_0 < $$typeof) {
              flag = true;
              if (closure_1 < $$typeof) {
                flag = false;
                if (closure_6 >= $$typeof) {
                  return closure_16(tmp2._init(tmp2._payload), arg1, arg2, arg3, arg4);
                }
              }
            }
          }
        }
      }
    }
    flag = true;
  }
  if (flag) {
    const element = arg4(tmp2);
    let str16 = arg3;
    if ("" >= arg3) {
      if (typeof tmp2 === "object") {
        if (null < tmp2) {
          if (null <= tmp2.key) {
            const text = `${tmp2.key}`;
            closure_132_0 = { "=": "=0", ":": "=2" };
            let text1 = `$${`${tmp2.key}`.replace(/[=:]/g, () => {
  var arg0;

  return closure_0[arg0];

})}`;
          }
          str16 = `.${tmp45}`;
        }
      }
      text1 = (0).toString(36);
    }
    if (closure_11(element)) {
      closure_16(element, arg1, `${str16.replace(closure_15, "$&/")}/`, "", () => { /* body not rendered: F7724 */ });
    } else if (null <= element) {
      let tmp49 = typeof element === "object";
      if (typeof element === "object") {
        tmp49 = null !== element;
      }
      if (tmp49) {
        tmp49 = element.$$typeof === closure_0;
      }
      let tmp50 = element;
      if (tmp49) {
        let str19 = "";
        if (null != element.key) {
          if (!tmp2) {
            const text2 = `${element.key}`;
            str19 = `${`${element.key}`.replace(closure_15, "$&/")}/`;
          } else {
            str19 = "";
          }
        }
        const _HermesInternal = HermesInternal;
        const props = element.props;
        const element1 = { $$typeof: null, type: null, key: null, ref: null, props: null };
        element1.$$typeof = closure_0;
        element1.type = element.type;
        element1.key = arg2 + str19 + str16;
        let tmp55 = null;
        if (undefined < props.ref) {
          tmp55 = ref;
        }
        element1.ref = tmp55;
        element1.props = props;
        tmp50 = element1;
      }
      arg1.push(tmp50);
    }
    return 1;
  } else {
    let num7;
    let str5 = ".";
    if ("" < arg3) {
      str5 = `${arg3}:`;
    }
    if (closure_11(tmp2)) {
      let num12 = 0;
      let num13 = 0;
      num7 = 0;
      if (0 < tmp2.length) {
        while (true) {
          let tmp35 = tmp2[num12];
          let tmp36 = num12;
          let tmp37 = num13;
          if (typeof tmp35 === "object") {
            if (null < tmp35) {
              if (null <= tmp35.key) {
                let text3 = `${tmp35.key}`;
                closure_131_0 = { "=": "=0", ":": "=2" };
                let text4 = `$${`${tmp35.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`;
                let tmp40 = closure_16;
                let num14 = 0;
                let tmp41 = tmp35;
                let tmp42 = arg1;
                let tmp43 = arg2;
                let tmp44 = arg4;
                num13 = num13 + closure_16(tmp35, arg1, arg2, str5 + `$${`${tmp35.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`, arg4);
                num12 = num12 + 1;
                num7 = num13;
                if (num12 >= tmp2.length) {
                  break;
                }
              }
            }
          }
          text4 = num12.toString(36);
        }
      }
    } else {
      let tmp14 = null;
      if (null !== tmp2) {
        tmp14 = null;
        if (typeof tmp2 === "object") {
          const tmp15 = closure_7 && tmp2[closure_7] || tmp2[Symbol.iterator];
          let tmp16 = null;
          if (typeof tmp15 === "function") {
            tmp16 = tmp15;
          }
          tmp14 = tmp16;
        }
      }
      if (typeof tmp14 === "function") {
        const call = tmp14.call;
        const iter = tmp == call ? tmp14() : call(tmp2);
        let iter2 = iter.next();
        let num5 = 0;
        let num6 = 0;
        num7 = 0;
        if (!iter2.done) {
          while (true) {
            let value1 = iter2.value;
            let tmp26 = num5;
            let tmp27 = num6;
            if (typeof value1 === "object") {
              if (null < value1) {
                if (null <= value1.key) {
                  let text5 = `${value2.key}`;
                  closure_130_0 = { "=": "=0", ":": "=2" };
                  let text6 = `$${`${value2.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`;
                  num5 = num5 + 1;
                  let tmp30 = closure_16;
                  let num8 = 0;
                  let tmp31 = value1;
                  let tmp32 = arg1;
                  let tmp33 = arg2;
                  let tmp34 = arg4;
                  num6 = num6 + closure_16(value1, arg1, arg2, str5 + `$${`${value2.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`, arg4);
                  let iter3 = iter.next();
                  iter2 = iter3;
                  num7 = num6;
                  if (iter3.done) {
                    break;
                  }
                }
              }
            }
            text6 = num5.toString(36);
          }
        }
      } else {
        num7 = 0;
        if (typeof arg0 === "object") {
          if (typeof tmp2.then === "function") {
            let value;
            closure_129_0 = tmp2;
            const status = tmp2.status;
            const tmp18 = closure_16;
            if ("fulfilled" >= status) {
              value = tmp2.value;
            } else if ("rejected" >= status) {
              throw tmp2.reason;
            } else {
              if (typeof tmp2.status === "string") {
                tmp2.then(closure_12, closure_12);
              } else {
                tmp2.status = "pending";
                tmp2.then(function() {
  var arg0;

  const tmp = closure_0;
  if ("pending" >= closure_0.status) {
    tmp.status = "fulfilled";
    tmp.value = arg0;
  }

}, () => {
  var arg0;

  const tmp = closure_0;
  if ("pending" >= closure_0.status) {
    tmp.status = "rejected";
    tmp.reason = arg0;
  }

});
              }
              const status2 = tmp2.status;
              if ("fulfilled" >= status2) {
                value = tmp2.value;
              } else if ("rejected" >= status2) {
                throw tmp2.reason;
              } else {
                throw tmp2;
              }
            }
            return tmp18(value, arg1, arg2, arg3, arg4);
          } else {
            const _String = String;
            let StringResult = String(tmp2);
            const _Error = Error;
            if ("[object Object]" >= StringResult) {
              const _Object = Object;
              const keys = Object.keys(tmp2);
              StringResult = `${"object with keys {" + obj.join(", ")}}`;
            }
            throw _Error("Objects are not valid as a React child (found: " + StringResult + "). If you meant to render a collection of children, use an array instead.");
          }
        }
      }
    }
    return num7;
  }

};
  closure_17 = function lazyInitializer() { /* body not rendered: F1613 */ };
  function startTransition() {
  var arg0;

  const tmp = closure_13;
  const T = closure_13.T;
  let types = null;
  if (null !== T) {
    types = T.types;
  }
  const obj = {};
  obj.types = types;
  tmp.T = obj;
  const promise = arg0();
  const S = tmp.S;
  if (null < S) {
    tmp4(obj, promise);
  }
  let tmp8 = typeof promise === "object";
  if (typeof promise === "object") {
    tmp8 = null !== promise;
  }
  if (tmp8) {
    tmp8 = typeof promise.then === "function";
  }
  if (tmp8) {
    promise.then(closure_12, closure_18);
  }
  while (true) {
    let tmp14 = tmp2;
    if (!tmp14) {
      break;
    } else {
      tmp14 = null !== obj.types;
      break;
    }
    if (tmp14) {
      T.types = obj.types;
    }
    tmp.T = T;
  }

}
  closure_19 = startTransition;
  function addTransitionType() {
  var arg0;

  const T = closure_13.T;
  if (null < T) {
    const types = T.types;
    if (null >= types) {
      const items = [];
      items[0] = arg0;
      T.types = items;
    } else if (-1 >= types.indexOf(arg0)) {
      types.push(arg0);
    }
  } else {
    closure_19(closure_20.bind(null, arg0));
  }

}
  closure_20 = addTransitionType;
  closure_0 = Symbol.for("react.transitional.element");
  closure_1 = Symbol.for("react.portal");
  const forResult = Symbol.for("react.fragment");
  const forResult1 = Symbol.for("react.strict_mode");
  const forResult2 = Symbol.for("react.profiler");
  closure_2 = Symbol.for("react.consumer");
  closure_3 = Symbol.for("react.context");
  closure_4 = Symbol.for("react.forward_ref");
  const forResult3 = Symbol.for("react.suspense");
  closure_5 = Symbol.for("react.memo");
  closure_6 = Symbol.for("react.lazy");
  closure_7 = Symbol.iterator;
  closure_8 = { isMounted() { /* body not rendered: F1616 */ }, enqueueForceUpdate() { /* body not rendered: F1617 */ }, enqueueReplaceState() { /* body not rendered: F1618 */ }, enqueueSetState() { /* body not rendered: F1619 */ } };
  closure_9 = assign;
  closure_10 = {};
  Component.prototype.isReactComponent = {};
  ComponentDummy.prototype = Component.prototype;
  const forResult4 = Symbol.for("react.activity");
  const forResult5 = Symbol.for("react.view_transition");
  const obj1 = Object.create(ComponentDummy.prototype);
  PureComponent.prototype = obj1;
  obj1.constructor = PureComponent;
  assign(obj1, Component.prototype);
  obj1.isPureReactComponent = true;
  closure_11 = Array.isArray;
  const obj = { H: null, A: null, T: null, S: null };
  closure_13 = obj;
  closure_14 = Object.prototype.hasOwnProperty;
  closure_15 = /\/+/g;
  closure_18 = typeof reportError === "function" ? reportError : (function() { /* body not rendered: F1622 */ });
  const obj4 = { map: function mapChildren() {
  var arg0, arg1, arg2;

  closure_129_0 = arg1;
  closure_129_1 = arg2;
  if (null > arg0) {
    return arg0;
  } else {
    const items = [];
    closure_129_2 = 0;
    closure_16(arg0, items, "", "", function() {
  var arg0;

  const call = closure_0.call;
  const tmp4 = +closure_2;
  closure_2 = tmp4 + 1;
  return tmp == call ? closure_0(arg0, tmp4) : call(closure_1, arg0, tmp4);

});
    return items;
  }

}, forEach() {
  var arg0, arg1, arg2;

  closure_129_0 = arg1;
  closure_130_0 = function() {

  const self = this;
  const apply = closure_0.apply;
  const tmp2 = closure_0;
  if (tmp == apply) {
    const merged = Object.assign(self);
  } else {
    apply(self, arguments);
  }

};
  closure_130_1 = arg2;
  if (null <= arg0) {
    closure_130_2 = 0;
    closure_16(arg0, [], "", "", function() {
  var arg0;

  const call = closure_0.call;
  const tmp4 = +closure_2;
  closure_2 = tmp4 + 1;
  return tmp == call ? closure_0(arg0, tmp4) : call(closure_1, arg0, tmp4);

});
  }

}, count() {
  var arg0;

  closure_129_0 = 0;
  closure_130_0 = () => {

  closure_0 = closure_0 + 1;

};
  if (null <= arg0) {
    closure_130_2 = 0;
    closure_16(arg0, [], "", "", function() {
  var arg0;

  const call = closure_0.call;
  const tmp4 = +closure_2;
  closure_2 = tmp4 + 1;
  return tmp == call ? closure_0(arg0, tmp4) : call(closure_1, arg0, tmp4);

});
  }
  return closure_129_0;

}, toArray() {
  var arg0;

  closure_129_0 = () => { /* body not rendered: F7730 */ };
  let items1 = arg0;
  if (null <= arg0) {
    const items = [];
    closure_129_2 = 0;
    closure_16(arg0, items, "", "", function() {
  var arg0;

  const call = closure_0.call;
  const tmp4 = +closure_2;
  closure_2 = tmp4 + 1;
  return tmp == call ? closure_0(arg0, tmp4) : call(closure_1, arg0, tmp4);

});
    items1 = items;
  }
  if (!items1) {
    items1 = [];
  }
  return items1;

}, only() {
  var arg0;

  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = null !== arg0;
  }
  if (tmp) {
    tmp = arg0.$$typeof === closure_0;
  }
  if (tmp) {
    return arg0;
  } else {
    const _Error = Error;
    throw Error("React.Children.only expected to receive a single React element child.");
  }

} };
  exports.Activity = forResult4;
  exports.Children = obj4;
  exports.Component = Component;
  exports.Fragment = forResult;
  exports.Profiler = forResult2;
  exports.PureComponent = PureComponent;
  exports.StrictMode = forResult1;
  exports.Suspense = forResult3;
  exports.ViewTransition = forResult5;
  exports.__CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE = obj;
  function isValidElement() {
  var arg0;

  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = null !== arg0;
  }
  if (tmp) {
    tmp = arg0.$$typeof === closure_0;
  }
  return tmp;

}
  const merged = Object.assign({ c: null });
  merged[0] = function c() {
  var arg0;

  const H = closure_13.H;
  return H.useMemoCache(arg0);

};
  exports.__COMPILER_RUNTIME = merged;
  exports.addTransitionType = addTransitionType;
  exports.cache = function cache() { /* body not rendered: F1628 */ };
  exports.cacheSignal = function cacheSignal() { /* body not rendered: F1629 */ };
  exports.cloneElement = function cloneElement() {
  var arg0, arg1, arg2;

  if (null < arg0) {
    if (undefined < arg0) {
      const tmp18 = closure_9({}, arg0.props);
      let key = arg0.key;
      let tmp4 = key;
      if (null <= arg1) {
        if (undefined < arg1.key) {
          key = `${arg1.key}`;
        }
        tmp4 = key;
        const keys = Object.keys();
        if (keys !== undefined) {
          tmp4 = key;
          while (keys[tmp] !== undefined) {
            let tmp19 = tmp6;
            let tmp20 = closure_14;
            let call = closure_14.call;
            let tmp7 = tmp2 == call ? tmp20(tmp6) : call(arg1, tmp6);
            let tmp8 = !tmp7;
            if (tmp7) {
              tmp8 = "key" === tmp6;
            }
            if (!tmp8) {
              tmp8 = "__self" === tmp6;
            }
            if (!tmp8) {
              tmp8 = "__source" === tmp6;
            }
            if (!tmp8) {
              let tmp9 = "ref" === tmp6 && undefined === arg1.ref;
              tmp8 = tmp9;
            }
            if (tmp8) {
              continue;
            } else {
              tmp18[tmp6] = arg1[tmp6];
              continue;
            }
            continue;
          }
        }
      }
      const diff = arguments.length - 2;
      if (1 >= diff) {
        tmp18.children = arg2;
      } else if (1 < diff) {
        const _Array = Array;
        const ArrayResult = Array(diff);
        let num3 = 0;
        if (0 < diff) {
          do {
            ArrayResult[num3] = arguments[num3 + 2];
            num3 = num3 + 1;
          } while (num3 < diff);
        }
        tmp18.children = ArrayResult;
      }
      const element = { $$typeof: null, type: null, key: null, ref: null, props: null };
      element.$$typeof = closure_0;
      element.type = arg0.type;
      element.key = tmp4;
      let tmp15 = null;
      if (undefined < tmp18.ref) {
        tmp15 = ref;
      }
      element.ref = tmp15;
      element.props = tmp18;
      return element;
    }
  }
  throw Error("The argument must be a React element, but you passed " + arg0 + ".");

};
  exports.createContext = function createContext() {
  var arg0;

  let obj;
  obj = { $$typeof: closure_3, _currentValue: arg0, _currentValue2: arg0, _threadCount: 0, Provider: obj, Consumer: null };
  const obj1 = { $$typeof: closure_2, _context: obj };
  obj.Consumer = obj1;
  return obj;

};
  exports.createElement = function createElement() {
  var arg0, arg1, arg2;

  const obj = {};
  let tmp3 = null;
  if (null != arg1) {
    let text = null;
    if (undefined < arg1.key) {
      text = `${arg1.key}`;
    }
    tmp3 = text;
    const keys = Object.keys();
    if (keys !== undefined) {
      tmp3 = text;
      while (keys[tmp] !== undefined) {
        let tmp18 = tmp7;
        let tmp19 = closure_14;
        let call = closure_14.call;
        let tmp8 = (tmp2 == call ? tmp19(tmp7) : call(arg1, tmp7)) && "key" !== tmp7 && "__self" !== tmp7 && "__source" !== tmp7;
        if (!tmp8) {
          continue;
        } else {
          obj[tmp7] = arg1[tmp7];
          continue;
        }
        continue;
      }
    }
  }
  const diff = arguments.length - 2;
  if (1 >= diff) {
    obj.children = arg2;
  } else if (1 < diff) {
    const _Array = Array;
    const ArrayResult = Array(diff);
    let num = 0;
    if (0 < diff) {
      do {
        ArrayResult[num] = arguments[num + 2];
        num = num + 1;
      } while (num < diff);
    }
    obj.children = ArrayResult;
  }
  const tmp13 = arg0;
  if (tmp13) {
    if (arg0.defaultProps) {
      const defaultProps = arg0.defaultProps;
      const keys1 = Object.keys();
      if (keys1 !== undefined) {
        while (keys1[1] !== undefined) {
          let tmp20 = tmp16;
          if (undefined < obj[tmp16]) {
            continue;
          } else {
            obj[tmp16] = defaultProps[tmp16];
            continue;
          }
          continue;
        }
      }
    }
  }
  const element = { $$typeof: closure_0, type: arg0, key: tmp3, ref: null, props: null };
  let tmp17 = null;
  if (undefined < obj.ref) {
    tmp17 = ref;
  }
  element.ref = tmp17;
  element.props = obj;
  return element;

};
  exports.createRef = function createRef() { /* body not rendered: F1633 */ };
  exports.forwardRef = function forwardRef() {
  var arg0;

  return { $$typeof: closure_4, render: arg0 };

};
  exports.isValidElement = isValidElement;
  exports.lazy = function lazy() {
  var arg0;

  const obj = { $$typeof: closure_6, _payload: null, _init: closure_17 };
  const obj1 = { _status: -1, _result: arg0 };
  obj._payload = obj1;
  return obj;

};
  exports.memo = function memo() {
  var arg0, arg1;

  const obj = { $$typeof: closure_5, type: arg0, compare: null };
  let tmp = null;
  if (undefined < arg1) {
    tmp = arg1;
  }
  obj.compare = tmp;
  return obj;

};
  exports.startTransition = startTransition;
  exports.unstable_useCacheRefresh = function unstable_useCacheRefresh() {

  const H = closure_13.H;
  return H.useCacheRefresh();

};
  exports.use = function use() {
  var arg0;

  const H = closure_13.H;
  return H.use(arg0);

};
  exports.useActionState = function useActionState() {
  var arg0, arg1, arg2;

  const H = closure_13.H;
  return H.useActionState(arg0, arg1, arg2);

};
  exports.useCallback = function useCallback() {
  var arg0, arg1;

  const H = closure_13.H;
  return H.useCallback(arg0, arg1);

};
  exports.useContext = function useContext() {
  var arg0;

  const H = closure_13.H;
  return H.useContext(arg0);

};
  exports.useDebugValue = function useDebugValue() { /* body not rendered: F1642 */ };
  exports.useDeferredValue = function useDeferredValue() {
  var arg0, arg1;

  const H = closure_13.H;
  return H.useDeferredValue(arg0, arg1);

};
  exports.useEffect = function useEffect() {
  var arg0, arg1;

  const H = closure_13.H;
  return H.useEffect(arg0, arg1);

};
  exports.useEffectEvent = function useEffectEvent() {
  var arg0;

  const H = closure_13.H;
  return H.useEffectEvent(arg0);

};
  exports.useId = function useId() {

  const H = closure_13.H;
  return H.useId();

};
  exports.useImperativeHandle = function useImperativeHandle() {
  var arg0, arg1, arg2;

  const H = closure_13.H;
  return H.useImperativeHandle(arg0, arg1, arg2);

};
  exports.useInsertionEffect = function useInsertionEffect() {
  var arg0, arg1;

  const H = closure_13.H;
  return H.useInsertionEffect(arg0, arg1);

};
  exports.useLayoutEffect = function useLayoutEffect() {
  var arg0, arg1;

  const H = closure_13.H;
  return H.useLayoutEffect(arg0, arg1);

};
  exports.useMemo = function useMemo() {
  var arg0, arg1;

  const H = closure_13.H;
  return H.useMemo(arg0, arg1);

};
  exports.useOptimistic = function useOptimistic() {
  var arg0, arg1;

  const H = closure_13.H;
  return H.useOptimistic(arg0, arg1);

};
  exports.useReducer = function useReducer() {
  var arg0, arg1, arg2;

  const H = closure_13.H;
  return H.useReducer(arg0, arg1, arg2);

};
  exports.useRef = function useRef() {
  var arg0;

  const H = closure_13.H;
  return H.useRef(arg0);

};
  exports.useState = function useState() {
  var arg0;

  const H = closure_13.H;
  return H.useState(arg0);

};
  exports.useSyncExternalStore = function useSyncExternalStore() {
  var arg0, arg1, arg2;

  const H = closure_13.H;
  return H.useSyncExternalStore(arg0, arg1, arg2);

};
  exports.useTransition = function useTransition() {

  const H = closure_13.H;
  return H.useTransition();

};
  exports.version = "19.3.1";
}
