module.exports = function f882(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function useLoadedNavigation() {

  const navigation = closure_3.useNavigation();
  closure_129_0 = navigation;
  const useResult = closure_2().use(closure_3.NavigationContainerRefContext);
  closure_129_1 = useResult;
  closure_129_2 = closure_2().useRef(true);
  closure_129_3 = closure_2().useRef([]);
  const effect = closure_2().useEffect(function() {

  closure_2.current = true;
  return function() {

  closure_2.current = false;

};

}, []);
  const items = [];
  items[0] = navigation;
  const callback = closure_2().useCallback(function() {

  if (closure_2.current) {
    const current = closure_3.current;
    closure_3.current = [];
    const item = current.forEach(function() {
  var arg0;

  let tmp;
  try {
    tmp = closure_0;
  } catch (e) {
    arg0(tmp);
  }

});
  }

}, items);
  closure_129_4 = callback;
  const items1 = [, ];
  items1[0] = callback;
  items1[1] = useResult;
  const effect1 = closure_2().useEffect(() => {

  let tmp2;
  try {
    const tmp = closure_1;
    if (tmp) {
      tmp2 = closure_4;
    }
  } catch (e) {
    tmp2();
  }

}, items1);
  const items2 = [, ];
  items2[0] = callback;
  items2[1] = useResult;
  return closure_2().useCallback(function() {
  var arg0;

  const current = closure_3.current;
  current.push(arg0);
  const tmp2 = closure_1;
  if (tmp2) {
    closure_4();
  }

}, items2);

};
  closure_5 = function useOptionalNavigation() {

  let tmp2;
  const state = closure_2().useState(null);
  [tmp2, ] = state;
  closure_129_1 = closure_4();
  const effect = closure_2().useEffect(() => {

  try {
  } catch (e) {
    closure_1(() => {
  var arg0;

  return closure_0(arg0);

});
  }

}, []);
  return tmp2;

};
  const obj = {};
  Object.defineProperty(obj, "useLoadedNavigation", { get: function useLoadedNavigation() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "useOptionalNavigation", { get: function useOptionalNavigation() {

  return closure_5;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp2 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_3 = require(633);
}
