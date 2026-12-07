module.exports = function f394(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj7;
  let tmp10;
  let tmp13;
  let tmp16;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(393);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(115);
  if (!_module1) {
    const obj10 = { default: null };
    obj10.default = _module1;
    tmp6 = obj10;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(403);
  if (!_module2) {
    const obj11 = { default: null };
    obj11.default = _module2;
    tmp8 = obj11;
  } else {
    tmp8 = _module2;
  }
  closure_2 = tmp8;
  const _module3 = require(229);
  if (!_module3) {
    const obj12 = { default: null };
    obj12.default = _module3;
    tmp10 = obj12;
  } else {
    tmp10 = _module3;
  }
  closure_3 = tmp10;
  const _module4 = require(47);
  const _module5 = require(356);
  if (!_module5) {
    const obj13 = { default: null };
    obj13.default = _module5;
    tmp13 = obj13;
  } else {
    tmp13 = _module5;
  }
  closure_4 = tmp13;
  const _module6 = require(351);
  if (!_module6) {
    const obj14 = { default: null };
    obj14.default = _module6;
    obj7 = obj14;
  } else {
    obj7 = _module6;
  }
  const _module7 = require(413);
  if (!_module7) {
    const obj15 = { default: null };
    obj15.default = _module7;
    tmp16 = obj15;
  } else {
    tmp16 = _module7;
  }
  closure_5 = tmp16;
  closure_6 = require(50);
  closure_7 = require(227);
  closure_8 = function AnimatedScrollViewWithInvertedRefreshControl() {
  var arg0;

  let tmp11;
  let tmp12;
  let tmp6;
  let tmp7;
  const ref = arg0.ref;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  closure_0 = arraySpreadResult;
  const items = [];
  items[0] = arraySpreadResult;
  const memo = closure_6.useMemo(() => { /* body not rendered: F8310 */ }, items);
  const intermediatePropsForScrollView = memo.intermediatePropsForScrollView;
  [tmp6, tmp7] = closure_5.default(memo.intermediatePropsForRefreshControl);
  const obj1 = {};
  const cloneElement = closure_6.cloneElement;
  const refreshControl = arraySpreadResult.refreshControl;
  const defaultResult = closure_5.default(memo.intermediatePropsForRefreshControl);
  HermesBuiltin.arraySpread(obj1, tmp6);
  obj1.ref = tmp7;
  const cloneElementResult = cloneElement(refreshControl, obj1);
  [tmp11, tmp12] = closure_5.default(intermediatePropsForScrollView);
  const obj4 = {};
  const defaultResult1 = closure_5.default(intermediatePropsForScrollView);
  const jsx = closure_7.jsx;
  const _default = closure_0.default;
  const defaultResult2 = closure_4.default(tmp12, ref);
  HermesBuiltin.arraySpread(obj4, tmp11);
  obj4.ref = defaultResult2;
  obj4.refreshControl = cloneElementResult;
  const _default2 = closure_3.default;
  obj4.style = _default2.compose(tmp11.style, tmp6.style);
  return jsx(_default, obj4);

};
  closure_9 = obj7.default(tmp4.default);
  closure_10 = function AnimatedScrollViewWithOrWithoutInvertedRefreshControl() {
  var arg0;

  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  if (arraySpreadResult.refreshControl <= null) {
    if (arraySpreadResult.style <= null) {
      const obj1 = { scrollEventThrottle: 0.0001 };
      const jsx2 = closure_7.jsx;
      HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      obj1.ref = arg0.ref;
      obj1.refreshControl = arraySpreadResult.refreshControl;
      return jsx2(closure_8, obj1);
    }
  }
  const obj = { scrollEventThrottle: 0.0001 };
  const jsx = closure_7.jsx;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.ref = arg0.ref;
  return jsx(closure_9, obj);

};
}
