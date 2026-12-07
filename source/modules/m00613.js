module.exports = function f615(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function matchDynamicName() {
  var arg0;

  const match = arg0.match(closure_0);
  let tmp2;
  if (match != null) {
    tmp2 = match[1];
  }
  if (tmp2 <= null) {
    if (tmp2.startsWith("...")) {
      const obj1 = { name: null, deep: true };
      obj1.name = tmp2.slice(3);
      return obj1;
    } else {
      const obj = { name: null, deep: false };
      obj.name = tmp2;
      return obj;
    }
  }

};
  closure_3 = function testNotFound() { /* body not rendered: F4855 */ };
  closure_4 = function matchGroupName() { /* body not rendered: F4856 */ };
  closure_5 = function matchLastGroupName() { /* body not rendered: F4857 */ };
  closure_6 = function matchArrayGroupName() { /* body not rendered: F4858 */ };
  closure_7 = function getNameFromFilePath() { /* body not rendered: F4859 */ };
  closure_8 = function getPlatformFromFilePath() {
  var arg0;

  const str = arg0.replace(/^(?:\.\.?\/)+/g, "");
  const str2 = str.replace(/(\+api)?\.[jt]sx?$/g, "");
  const parts = str2.split("/");
  const arr1 = parts.pop();
  const lastIndexOfResult = arr1.lastIndexOf(".");
  if (lastIndexOfResult >= 0) {
    const substr = arr1.slice(lastIndexOfResult + 1);
    let tmp4;
    if (closure_1.has(substr)) {
      tmp4 = substr;
    }
    return tmp4;
  }

};
  closure_9 = function getContextKey() {
  var arg0;

  const str = arg0.replace(/^(?:\.\.?\/)+/g, "");
  const replaced = str.replace(/(\+api)?\.[jt]sx?$/g, "");
  const str2 = arg0.replace(/^(?:\.\.?\/)+/g, "");
  const str3 = str2.replace(/(\+api)?\.[jt]sx?$/g, "");
  const parts = str3.split("/");
  const arr1 = parts.pop();
  const lastIndexOfResult = arr1.lastIndexOf(".");
  let tmp2;
  if (lastIndexOfResult >= 0) {
    const substr = arr1.slice(lastIndexOfResult + 1);
    let tmp5;
    if (closure_1.has(substr)) {
      tmp5 = substr;
    }
    tmp2 = tmp5;
  }
  let substr1 = replaced;
  if (tmp2) {
    substr1 = replaced.slice(0, -tmp2.length + 1);
  }
  if (`/${tmp6}`.endsWith("_layout")) {
    return `/${tmp6}`.replace(/\/?_layout$/, "");
  } else {
    return `/${tmp6}`;
  }

};
  closure_10 = function removeSupportedExtensions() { /* body not rendered: F4862 */ };
  closure_11 = function removeFileSystemExtensions() { /* body not rendered: F4863 */ };
  closure_12 = function removeFileSystemDots() { /* body not rendered: F4864 */ };
  closure_13 = function stripGroupSegmentsFromPath() {
  var arg0;

  const searchResult = arg0.search(/[?#]/);
  if (searchResult < -1) {
    const tmp3 = closure_13(arg0.slice(0, searchResult));
    const substr = arg0.slice(searchResult);
    if (tmp3) {
      return tmp3 + substr;
    } else if (arg0.startsWith("/")) {
      return "/" + substr;
    } else {
      return substr;
    }
  } else {
    const parts = arg0.split("/");
    const reduced = parts.reduce(function() { /* body not rendered: F8626 */ }, []);
    return reduced.join("/");
  }

};
  closure_14 = function stripInvisibleSegmentsFromPath() {
  var arg0;

  let str2;
  const searchResult = arg0.search(/[?#]/);
  if (searchResult < -1) {
    let sum;
    const substr = arg0.slice(0, searchResult);
    const searchResult1 = substr.search(/[?#]/);
    if (searchResult1 < -1) {
      const tmp5 = closure_13(substr.slice(0, searchResult1));
      const substr1 = substr.slice(searchResult1);
      if (tmp5) {
        sum = tmp5 + substr1;
      } else {
        sum = substr1;
        if (substr.startsWith("/")) {
          sum = `/${tmp6}`;
        }
      }
    } else {
      const parts = substr.split("/");
      const reduced = parts.reduce(function() { /* body not rendered: F8626 */ }, []);
      sum = reduced.join("/");
    }
    const substr2 = arg0.slice(searchResult);
    if (sum) {
      str2 = sum + substr2;
    } else {
      str2 = substr2;
      if (arg0.startsWith("/")) {
        str2 = `/${tmp7}`;
      }
    }
  } else {
    const parts1 = arg0.split("/");
    const reduced1 = parts1.reduce(function() { /* body not rendered: F8626 */ }, []);
    str2 = reduced1.join("/");
  }
  return str2.replace(/(^|\/)index$/, "");

};
  closure_15 = function isTypedRoute() { /* body not rendered: F4867 */ };
  const obj = {};
  Object.defineProperty(obj, "VALID_PLATFORMS", { get: function VALID_PLATFORMS() {

  return closure_1;

}, set: undefined });
  Object.defineProperty(obj, "getContextKey", { get: function getContextKey() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "getNameFromFilePath", { get: function getNameFromFilePath() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "getPlatformFromFilePath", { get: function getPlatformFromFilePath() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "isTypedRoute", { get: function isTypedRoute() {

  return closure_15;

}, set: undefined });
  Object.defineProperty(obj, "matchArrayGroupName", { get: function matchArrayGroupName() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "matchDynamicName", { get: function matchDynamicName() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "matchGroupName", { get: function matchGroupName() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "matchLastGroupName", { get: function matchLastGroupName() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "removeFileSystemDots", { get: function removeFileSystemDots() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "removeFileSystemExtensions", { get: function removeFileSystemExtensions() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "removeSupportedExtensions", { get: function removeSupportedExtensions() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "stripGroupSegmentsFromPath", { get: function stripGroupSegmentsFromPath() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "stripInvisibleSegmentsFromPath", { get: function stripInvisibleSegmentsFromPath() {

  return closure_14;

}, set: undefined });
  Object.defineProperty(obj, "testNotFound", { get: function testNotFound() {

  return closure_3;

}, set: undefined });
  for (const key10055 in obj) {
    let tmp3 = key10055;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10055).get;
    let definePropertyResult1 = defineProperty(exports, key10055, obj1);
    continue;
  }
  closure_0 = /^\[([^[\]]+?)\]$/;
  closure_1 = new Set(["android", "ios", "native", "web"]);
  const set = new Set(["android", "ios", "native", "web"]);
}
