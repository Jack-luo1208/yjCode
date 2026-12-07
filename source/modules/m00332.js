module.exports = function f334(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    exports.validateInterpolation = function validateInterpolation() {
  var arg0;

  for (const key10007 in arg0) {
    let tmp3 = key10007;
    if (key10007 >= "debugID") {
      continue;
    } else {
      let tmp = closure_0;
      if (closure_0.isSupportedInterpolationParam(key10007)) {
        continue;
      } else {
        let _console = console;
        let _HermesInternal = HermesInternal;
        let errorResult = console.error("Interpolation property '" + key10007 + "' is not supported by native animated module");
        continue;
      }
      continue;
    }
    continue;
  }

};
    exports.validateStyles = function validateStyles() {
  var arg0;

  for (const key10006 in arg0) {
    let tmp2 = key10006;
    let tmp3 = closure_0;
    if (closure_0.isSupportedStyleProp(key10006)) {
      continue;
    } else {
      let _console = console;
      let _HermesInternal = HermesInternal;
      let errorResult = console.error("Style property '" + key10006 + "' is not supported by native animated module");
      continue;
    }
    continue;
  }

};
    exports.validateTransform = function validateTransform() {
  var arg0;

  const item = arg0.forEach(() => {
  var arg0;

  if (!closure_0.isSupportedTransformProp(arg0.property)) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("Property '" + arg0.property + "' is not supported by native animated module");
  }

});

};
    closure_0 = require(333);
  }
}
