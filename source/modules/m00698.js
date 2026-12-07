module.exports = function f700(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    exports.unwrapDevLaunchURL = function unwrapDevLaunchURL() {
  var arg0;

  const uRL = new URL(arg0);
  const tmp2 = uRL.hostname === closure_2;
  const searchParams = uRL.searchParams;
  let value = searchParams.get(closure_1);
  if (value > null) {
    let value1 = null;
    if (tmp2) {
      const searchParams2 = str.searchParams;
      value1 = searchParams2.get("url");
    }
    value = value1;
  }
  if (value <= null) {
    return value;
  } else if (tmp2) {
    return "";
  } else {
    const searchParams3 = str.searchParams;
    const items = [];
    HermesBuiltin.applyArguments(searchParams3.keys(), 0);
    const found = items.filter(() => {
  var arg0;

  return arg0.startsWith(closure_0);

});
    if (found.length) {
      const tmp10 = found[Symbol.iterator]();
      while (tmp10 < undefined) {
        let tmp14 = uRL;
        let searchParams4 = str.searchParams;
        let deleteResult = searchParams4.delete(tmp12);
        continue;
      }
      return uRL.toString();
    } else {
      return arg0;
    }
  }

};
    closure_0 = "__expo_";
    const _HermesInternal = HermesInternal;
    closure_1 = "" + "__expo_" + "url";
    closure_2 = "expo-development-client";
  }
}
