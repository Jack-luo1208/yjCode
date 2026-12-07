module.exports = function f838(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10710 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(300);
  closure_1 = _module1;
  closure_2 = require(227);
  closure_3 = _module1.requireNativeComponent("RNCMaskedView");
  const Component = tmp4.Component;
  class MaskedView extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      merged._hasWarnedInvalidRenderMask = false;
      return merged;
    }
    render() {
      self = this;
      props = this.props;
      ({ maskElement, children } = props);
      arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ maskElement: 0, children: 0 }));
      if (closure_1_0.isValidElement(maskElement)) {
        tmp10 = closure_1_2;
        tmp11 = closure_1_3;
        obj1 = {};
        tmp12 = obj1;
        tmp13 = arraySpreadResult;
        jsxs = closure_1_2.jsxs;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
        tmp15 = closure_1_1;
        obj4 = { pointerEvents: "none", style: null, children: null };
        obj4.style = closure_1_1.StyleSheet.absoluteFill;
        obj4.children = maskElement;
        items = [, ];
        items[0] = closure_1_2.jsx(closure_1_1.View, obj4);
        items[1] = children;
        obj1.children = items;
        return jsxs(closure_1_3, obj1);
      } else {
        if (!self._hasWarnedInvalidRenderMask) {
          tmp3 = globalThis;
          _console = console;
          str = "MaskedView: Invalid `maskElement` prop was passed to MaskedView. Expected a React Element. No mask will render.";
          warnResult = console.warn("MaskedView: Invalid `maskElement` prop was passed to MaskedView. Expected a React Element. No mask will render.");
          flag = true;
          self._hasWarnedInvalidRenderMask = true;
        }
        tmp5 = closure_1_2;
        tmp6 = closure_1_1;
        obj = {};
        tmp7 = obj;
        tmp8 = arraySpreadResult;
        jsx = closure_1_2.jsx;
        View = closure_1_1.View;
        arraySpreadResult2 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
        obj.children = children;
        return jsx(View, obj);
      }
    }
  }
  const prototype = MaskedView.prototype;
  closure_5 = MaskedView;
  closure_4 = MaskedView;
}
