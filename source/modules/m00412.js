module.exports = function f414(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp13;
    let tmp15;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_7;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(320);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    closure_1 = require(353);
    const _module1 = require(229);
    if (!_module1) {
      const obj7 = { default: null };
      obj7.default = _module1;
      tmp10 = obj7;
    } else {
      tmp10 = _module1;
    }
    const _module2 = require(47);
    const _module3 = require(356);
    if (!_module3) {
      const obj8 = { default: null };
      obj8.default = _module3;
      tmp13 = obj8;
    } else {
      tmp13 = _module3;
    }
    closure_2 = tmp13;
    const _module4 = require(50);
    closure_3 = _module4;
    closure_129_0 = _module4;
    closure_129_1 = undefined;
    if (!_module4) {
      const obj9 = {};
      closure_129_1 = obj9;
      if (_module4) {
        const _Object3 = Object;
        const keys = Object.keys(_module4);
        const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10394 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      obj9.default = _module4;
      tmp15 = obj9;
    } else {
      tmp15 = _module4;
    }
    closure_4 = tmp15;
    closure_5 = require(227);
    const obj10 = { fill: null, header: null };
    const _default = tmp10.default;
    obj10.fill = { flex: 1 };
    obj10.header = { zIndex: 10 };
    closure_6 = _default.create(obj10);
    closure_7 = function ScrollViewStickyHeader() {
  var arg0;

  let tmp10;
  let tmp12;
  let tmp14;
  let tmp18;
  let tmp4;
  let tmp6;
  let tmp8;
  const ref = arg0.ref;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  closure_0 = arraySpreadResult;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  closure_10 = undefined;
  closure_11 = undefined;
  closure_12 = undefined;
  closure_13 = undefined;
  closure_14 = undefined;
  closure_15 = undefined;
  closure_16 = undefined;
  closure_17 = undefined;
  closure_18 = undefined;
  closure_19 = undefined;
  closure_20 = undefined;
  closure_21 = undefined;
  const inverted = arraySpreadResult.inverted;
  closure_1 = inverted;
  const scrollViewHeight = arraySpreadResult.scrollViewHeight;
  closure_2 = scrollViewHeight;
  const hiddenOnScroll = arraySpreadResult.hiddenOnScroll;
  closure_3 = hiddenOnScroll;
  const scrollAnimatedValue = arraySpreadResult.scrollAnimatedValue;
  closure_4 = scrollAnimatedValue;
  const obj = closure_3;
  const nextHeaderLayoutY = arraySpreadResult.nextHeaderLayoutY;
  const state = closure_3.useState(false);
  [tmp4, ] = state;
  const state1 = obj.useState(0);
  [tmp6, ] = state1;
  const state2 = obj.useState(0);
  [tmp8, ] = state2;
  const state3 = obj.useState(null);
  [tmp10, ] = state3;
  const state4 = obj.useState(nextHeaderLayoutY);
  [tmp12, ] = state4;
  const state5 = obj.useState(false);
  [tmp14, ] = state5;
  const items = [, , , ];
  items[0] = scrollAnimatedValue;
  items[1] = tmp8;
  items[2] = tmp6;
  items[3] = hiddenOnScroll;
  const defaultResult = closure_2.default(obj.useCallback(() => { /* body not rendered: F8367 */ }, []), ref);
  const memo = obj.useMemo(() => { /* body not rendered: F8368 */ }, items);
  closure_17 = memo;
  const state6 = obj.useState(function() { /* body not rendered: F8369 */ });
  [tmp18, ] = state6;
  closure_19 = obj.useRef(true);
  closure_20 = obj.useRef(null);
  const items1 = [];
  items1[0] = tmp10;
  const effect = obj.useEffect(function() {

  if (closure_11 < 0) {
    if (tmp <= null) {
      closure_19.current = false;
    }
  }

}, items1);
  const callback = obj.useCallback(function() {
  var arg0;

  const value = arg0.value;
  closure_0 = value;
  if (value >= 0) {
    if (!closure_19.current) {
      tmp.current = true;
    }
  }
  const tmp2 = closure_20;
  if (closure_20.current <= null) {
    const _clearTimeout = clearTimeout;
    clearTimeout(tmp2.current);
  }
  tmp2.current = setTimeout(function() { /* body not rendered: F10395 */ }, 15);

}, []);
  closure_21 = callback;
  const items2 = [, , , , , , , , , ];
  items2[0] = tmp12;
  items2[1] = tmp4;
  items2[2] = tmp8;
  items2[3] = tmp6;
  items2[4] = scrollViewHeight;
  items2[5] = scrollAnimatedValue;
  items2[6] = inverted;
  items2[7] = memo;
  items2[8] = callback;
  items2[9] = tmp14;
  const effect1 = obj.useEffect(function() { /* body not rendered: F8372 */ }, items2);
  const Children = closure_4.Children;
  const onlyResult = Children.only(arraySpreadResult.children);
  let tmp23 = null;
  if (tmp14) {
    tmp23 = null;
    if (tmp10 != null) {
      const obj1 = { style: null };
      const obj8 = { transform: null };
      const obj9 = { translateY: null };
      obj9.translateY = tmp10;
      const items3 = [];
      items3[0] = obj9;
      obj8.transform = items3;
      obj1.style = obj8;
      tmp23 = obj1;
    }
  }
  const obj10 = { collapsable: false, nativeID: arraySpreadResult.nativeID, onLayout: function _onLayout() { /* body not rendered: F8373 */ }, ref: defaultResult, style: null, passthroughAnimatedPropExplicitValues: tmp23, children: null };
  const items4 = [, , ];
  items4[0] = onlyResult.props.style;
  items4[1] = closure_6.header;
  const obj11 = { transform: null };
  const items5 = [];
  items5[0] = { translateY: tmp18 };
  obj11.transform = items5;
  items4[2] = obj11;
  obj10.style = items4;
  const obj12 = { onLayout: "type", style: "mark" };
  obj12.style = closure_6.fill;
  const jsx = closure_5.jsx;
  const View = closure_0.default.View;
  obj10.children = obj.cloneElement(onlyResult, obj12);
  return jsx(View, obj10);

};
  }
}
