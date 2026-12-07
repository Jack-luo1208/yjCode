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
  function isValidElement() { /* body not rendered: F1610 */ }
  const merged = Object.assign({ c: null });
  merged[0] = function c() { /* body not rendered: F1627 */ };
  exports.__COMPILER_RUNTIME = merged;
  exports.addTransitionType = addTransitionType;
  exports.cache = function cache() { /* body not rendered: F1628 */ };
  exports.cacheSignal = function cacheSignal() { /* body not rendered: F1629 */ };
  exports.cloneElement = function cloneElement() { /* body not rendered: F1630 */ };
  exports.createContext = function createContext() { /* body not rendered: F1631 */ };
  exports.createElement = function createElement() { /* body not rendered: F1632 */ };
  exports.createRef = function createRef() { /* body not rendered: F1633 */ };
  exports.forwardRef = function forwardRef() { /* body not rendered: F1634 */ };
  exports.isValidElement = isValidElement;
  exports.lazy = function lazy() { /* body not rendered: F1635 */ };
  exports.memo = function memo() { /* body not rendered: F1636 */ };
  exports.startTransition = startTransition;
  exports.unstable_useCacheRefresh = function unstable_useCacheRefresh() { /* body not rendered: F1637 */ };
  exports.use = function use() { /* body not rendered: F1638 */ };
  exports.useActionState = function useActionState() { /* body not rendered: F1639 */ };
  exports.useCallback = function useCallback() { /* body not rendered: F1640 */ };
  exports.useContext = function useContext() { /* body not rendered: F1641 */ };
  exports.useDebugValue = function useDebugValue() { /* body not rendered: F1642 */ };
  exports.useDeferredValue = function useDeferredValue() { /* body not rendered: F1643 */ };
  exports.useEffect = function useEffect() { /* body not rendered: F1644 */ };
  exports.useEffectEvent = function useEffectEvent() { /* body not rendered: F1645 */ };
  exports.useId = function useId() { /* body not rendered: F1646 */ };
  exports.useImperativeHandle = function useImperativeHandle() { /* body not rendered: F1647 */ };
  exports.useInsertionEffect = function useInsertionEffect() { /* body not rendered: F1648 */ };
  exports.useLayoutEffect = function useLayoutEffect() { /* body not rendered: F1649 */ };
  exports.useMemo = function useMemo() { /* body not rendered: F1650 */ };
  exports.useOptimistic = function useOptimistic() { /* body not rendered: F1651 */ };
  exports.useReducer = function useReducer() { /* body not rendered: F1652 */ };
  exports.useRef = function useRef() { /* body not rendered: F1653 */ };
  exports.useState = function useState() { /* body not rendered: F1654 */ };
  exports.useSyncExternalStore = function useSyncExternalStore() { /* body not rendered: F1655 */ };
  exports.useTransition = function useTransition() { /* body not rendered: F1656 */ };
  exports.version = "19.3.1";
}
