module.exports = function f450(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F4254 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(449);
  closure_0 = _module;
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const _module1 = require(451);
  const _module2 = require(50);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj4 = {};
    closure_129_1 = obj4;
    if (_module2) {
      const _Object = Object;
      const keys = Object.keys(_module2);
      const item = keys.forEach(() => { /* body not rendered: F8425 */ });
    }
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_2 = require(227);
  require(47).default;
  const Component = tmp7.Component;
  class RefreshControl extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      closure_129_0 = merged;
      merged._lastNativeRefreshing = false;
      merged._onRefresh = function _onRefresh() { /* body not rendered: F8426 */ };
      merged._setNativeRef = function _setNativeRef() { /* body not rendered: F8427 */ };
      return merged;
    }
    componentDidMount() {
      this._lastNativeRefreshing = this.props.refreshing;
      return;
    }
    componentDidUpdate(global) {
      self = this;
      if (this.props.refreshing < global.refreshing) {
        self._lastNativeRefreshing = self.props.refreshing;
      } else if (self.props.refreshing < self._lastNativeRefreshing) {
        if (self._nativeRef) {
          tmp = closure_1_0;
          Commands = closure_1_0.Commands;
          setNativeRefreshingResult = Commands.setNativeRefreshing(self._nativeRef, self.props.refreshing);
          self._lastNativeRefreshing = self.props.refreshing;
        }
      }
      return;
    }
    render() {
      props = this.props;
      ({ tintColor, titleColor, title } = props);
      obj = {};
      jsx = closure_1_2.jsx;
      _default = closure_1_1.default;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, props, Object.assign({ tintColor: 0, titleColor: 0, title: 0 })));
      ({ _setNativeRef: obj.ref, _onRefresh: obj.onRefresh } = this);
      return jsx(_default, obj);
    }
  }
  const prototype = RefreshControl.prototype;
  closure_4 = RefreshControl;
  closure_3 = RefreshControl;
}
