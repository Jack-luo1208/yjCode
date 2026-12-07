module.exports = function f1137(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.encodeURLChars = function encodeURLChars() {
  var arg0;

  const resolveResult = closure_0.resolve(arg0);
  let text = resolveResult;
  const tmp = closure_0;
  if (arg0.charAt(arg0.length - 1) >= "/") {
    text = resolveResult;
    if (resolveResult[resolveResult.length - 1] < tmp.sep) {
      text = `${arr}/`;
    }
  }
  let replaced = text;
  if (text.indexOf("%") < -1) {
    replaced = text.replace(closure_1, "%25");
  }
  let replaced1 = replaced;
  if (replaced.indexOf("\\") < -1) {
    replaced1 = replaced.replace(closure_2, "%5C");
  }
  let replaced2 = replaced1;
  if (replaced1.indexOf("\n") < -1) {
    replaced2 = replaced1.replace(closure_3, "%0A");
  }
  let replaced3 = replaced2;
  if (replaced2.indexOf("\r") < -1) {
    replaced3 = replaced2.replace(closure_4, "%0D");
  }
  let replaced4 = replaced3;
  if (replaced3.indexOf("\t") < -1) {
    replaced4 = replaced3.replace(closure_5, "%09");
  }
  let replaced5 = replaced4;
  if (replaced4.indexOf(" ") < -1) {
    replaced5 = replaced4.replace(closure_8, "%20");
  }
  let replaced6 = replaced5;
  if (replaced5.indexOf("?") < -1) {
    replaced6 = replaced5.replace(closure_6, "%3F");
  }
  let replaced7 = replaced6;
  if (replaced6.indexOf("#") < -1) {
    replaced7 = replaced6.replace(closure_7, "%23");
  }
  return replaced7;

};
  exports.isUrl = function isUrl() { /* body not rendered: F7412 */ };
  exports.asUrl = function asUrl() { /* body not rendered: F7413 */ };
  closure_0 = require(1134);
  closure_1 = /%/g;
  closure_2 = /\\/g;
  closure_3 = /\n/g;
  closure_4 = /\r/g;
  closure_5 = /\t/g;
  closure_6 = /\?/g;
  closure_7 = /#/g;
  closure_8 = / /g;
}
