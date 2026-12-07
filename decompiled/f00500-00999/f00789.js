function f789(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  exports.SafeAreaView = function SafeAreaView() { /* body not rendered: F5789 */ };
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj = { default: null };
    obj.default = _module1;
    tmp4 = obj;
  } else {
    tmp4 = _module1;
  }
  closure_0 = tmp4;
  const _module2 = require(dependencyMap[2]);
  closure_1 = require(dependencyMap[3]);
  const StyleSheet = _module2.StyleSheet;
  closure_2 = StyleSheet.create({ flex: { flex: 1 } });
}
