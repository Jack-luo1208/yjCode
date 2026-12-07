module.exports = function f594(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.useEvent = function useEvent() {
  var arg0, arg1;

  let tmp3;
  let tmp = arg2;
  if (arg2 >= undefined) {
    tmp = null;
  }
  closure_129_0 = undefined;
  const obj = closure_0;
  const state = obj.useState(tmp);
  [tmp3, ] = state;
  function listener() {
  var arg0;

  return closure_0(arg0);

}
  closure_130_0 = arg0;
  closure_130_1 = arg1;
  const ref = obj.useRef(listener);
  closure_130_2 = ref;
  ref.current = listener;
  const items = [, , ];
  items[0] = arg0;
  items[1] = arg1;
  items[2] = ref;
  const effect = obj.useEffect(function() {

  closure_0 = closure_0.addListener(closure_1, function callback() {

  const current = closure_2.current;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_2);

});
  return function() {

  return closure_0.remove();

};

}, items);
  return tmp3;

};
  exports.useEventListener = function useEventListener() {
  var arg0, arg1, arg2;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const ref = closure_0.useRef(arg2);
  closure_129_2 = ref;
  ref.current = arg2;
  const items = [, , ];
  items[0] = arg0;
  items[1] = arg1;
  items[2] = ref;
  const effect = closure_0.useEffect(function() {

  closure_0 = closure_0.addListener(closure_1, function callback() {

  const current = closure_2.current;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_2);

});
  return function() {

  return closure_0.remove();

};

}, items);

};
  closure_0 = require(50);
}
