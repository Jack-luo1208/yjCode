function f53(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  class Component {
    constructor(arg0, arg1, arg2) {
      tmp = arg2;
      this.props = arg0;
      this.context = arg1;
      this.refs = closure_1_10;
      if (!arg2) {
        tmp = closure_1_8;
      }
      this.updater = tmp;
      return;
    }
    setState(arg0, arg1) {
      if (typeof arg0 !== "object") {
        if (typeof arg0 !== "function") {
          tmp3 = null;
          if (null <= arg0) {
            tmp2 = globalThis;
            _Error = Error;
            str = "takes an object of state variables to update or a function which returns an object of state variables.";
            throw Error("takes an object of state variables to update or a function which returns an object of state variables.");
          }
        }
      }
      updater = this.updater;
      enqueueSetStateResult = updater.enqueueSetState(this, arg0, arg1, "setState");
      return;
    }
    forceUpdate(arg0) {
      updater = this.updater;
      enqueueForceUpdateResult = updater.enqueueForceUpdate(this, arg0, "forceUpdate");
      return;
    }
  }
  class ComponentDummy {
    constructor() {
      return;
    }
  }
  class PureComponent {
    constructor(arg0, arg1, arg2) {
      tmp = arg2;
      this.props = arg0;
      this.context = arg1;
      this.refs = closure_1_10;
      if (!arg2) {
        tmp = closure_1_8;
      }
      this.updater = tmp;
      return;
    }
  }
  closure_12 = function noop() { /* body not rendered: F1609 */ };
  closure_16 = function mapIntoArray() { /* body not rendered: F1611 */ };
  closure_17 = function lazyInitializer() { /* body not rendered: F1613 */ };
  function startTransition() { /* body not rendered: F1614 */ }
  closure_19 = startTransition;
  function addTransitionType() { /* body not rendered: F1615 */ }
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
  const obj4 = { map: function mapChildren() { /* body not rendered: F1612 */ }, forEach() { /* body not rendered: F1623 */ }, count() { /* body not rendered: F1624 */ }, toArray() { /* body not rendered: F1625 */ }, only() { /* body not rendered: F1626 */ } };
  arg5.Activity = forResult4;
  arg5.Children = obj4;
  arg5.Component = Component;
  arg5.Fragment = forResult;
  arg5.Profiler = forResult2;
  arg5.PureComponent = PureComponent;
  arg5.StrictMode = forResult1;
  arg5.Suspense = forResult3;
  arg5.ViewTransition = forResult5;
  arg5.__CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE = obj;
  function isValidElement() { /* body not rendered: F1610 */ }
  const merged = Object.assign({ c: null });
  merged[0] = function c() { /* body not rendered: F1627 */ };
  arg5.__COMPILER_RUNTIME = merged;
  arg5.addTransitionType = addTransitionType;
  arg5.cache = function cache() { /* body not rendered: F1628 */ };
  arg5.cacheSignal = function cacheSignal() { /* body not rendered: F1629 */ };
  arg5.cloneElement = function cloneElement() { /* body not rendered: F1630 */ };
  arg5.createContext = function createContext() { /* body not rendered: F1631 */ };
  arg5.createElement = function createElement() { /* body not rendered: F1632 */ };
  arg5.createRef = function createRef() { /* body not rendered: F1633 */ };
  arg5.forwardRef = function forwardRef() { /* body not rendered: F1634 */ };
  arg5.isValidElement = isValidElement;
  arg5.lazy = function lazy() { /* body not rendered: F1635 */ };
  arg5.memo = function memo() { /* body not rendered: F1636 */ };
  arg5.startTransition = startTransition;
  arg5.unstable_useCacheRefresh = function unstable_useCacheRefresh() { /* body not rendered: F1637 */ };
  arg5.use = function use() { /* body not rendered: F1638 */ };
  arg5.useActionState = function useActionState() { /* body not rendered: F1639 */ };
  arg5.useCallback = function useCallback() { /* body not rendered: F1640 */ };
  arg5.useContext = function useContext() { /* body not rendered: F1641 */ };
  arg5.useDebugValue = function useDebugValue() { /* body not rendered: F1642 */ };
  arg5.useDeferredValue = function useDeferredValue() { /* body not rendered: F1643 */ };
  arg5.useEffect = function useEffect() { /* body not rendered: F1644 */ };
  arg5.useEffectEvent = function useEffectEvent() { /* body not rendered: F1645 */ };
  arg5.useId = function useId() { /* body not rendered: F1646 */ };
  arg5.useImperativeHandle = function useImperativeHandle() { /* body not rendered: F1647 */ };
  arg5.useInsertionEffect = function useInsertionEffect() { /* body not rendered: F1648 */ };
  arg5.useLayoutEffect = function useLayoutEffect() { /* body not rendered: F1649 */ };
  arg5.useMemo = function useMemo() { /* body not rendered: F1650 */ };
  arg5.useOptimistic = function useOptimistic() { /* body not rendered: F1651 */ };
  arg5.useReducer = function useReducer() { /* body not rendered: F1652 */ };
  arg5.useRef = function useRef() { /* body not rendered: F1653 */ };
  arg5.useState = function useState() { /* body not rendered: F1654 */ };
  arg5.useSyncExternalStore = function useSyncExternalStore() { /* body not rendered: F1655 */ };
  arg5.useTransition = function useTransition() { /* body not rendered: F1656 */ };
  arg5.version = "19.3.1";
}
