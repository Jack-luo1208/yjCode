module.exports = function f286(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const deserialize = require(285).deserialize;
  closure_0 = deserialize;
  const serialize = require(287).serialize;
  closure_1 = serialize;
  Object.defineProperty(exports, "__esModule", { value: true }).default = typeof structuredClone === "function" ? (() => {
  var arg0, arg1;

  let structuredCloneResult;
  const tmp = arg1;
  if (!tmp) {
    const _structuredClone = structuredClone;
    structuredCloneResult = structuredClone(arg0);
  } else {
    structuredCloneResult = closure_0(closure_1(arg0, arg1));
  }
  return structuredCloneResult;

}) : (() => {
  var arg0, arg1;

  let tmp;
  let tmp2;
  try {
    tmp = closure_0;
    tmp2 = closure_1;
  } catch (e) {
    return tmp(tmp2(arg0, arg1));
  }

});
  exports.deserialize = deserialize;
  exports.serialize = serialize;
}
