module.exports = function f765(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.usePrevious = function usePrevious() {
  var arg0;

  closure_129_0 = arg0;
  const ref = closure_0.useRef(undefined);
  closure_129_1 = ref;
  const effect = closure_0.useEffect(function() {

  closure_1.current = closure_0;

});
  return ref.current;

};
  closure_0 = require(50);
}
