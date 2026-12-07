module.exports = function f267(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "TextDecoderStream", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "TextEncoderStream", obj1);
  class TextDecoderStream extends TransformStream {
    constructor(global, require) {
      textDecoder = new TextDecoder(global, require);
      closure_129_0 = textDecoder;
      obj = { transform: null, flush() {
  var arg0;

  const decodeResult = closure_0.decode();
  if (decodeResult) {
    arg0.enqueue(decodeResult);
  }

} };
      transform = function transform() {
  var arg0, arg1;

  const decodeResult = closure_0.decode(arg0, { stream: true });
  if (decodeResult) {
    arg1.enqueue(decodeResult);
  }

};
      obj.transform = transform;
      tmp1 = new tmp(obj, require, transform);
      tmp1.decoder = textDecoder;
      return tmp1;
    }
  }
  const prototype = TextDecoderStream.prototype;
  Object.defineProperty(prototype, "encoding", { get: function encoding() { /* body not rendered: F3107 */ }, set: undefined });
  Object.defineProperty(prototype, "fatal", { get: function fatal() { /* body not rendered: F3108 */ }, set: undefined });
  Object.defineProperty(prototype, "ignoreBOM", { get: function ignoreBOM() { /* body not rendered: F3109 */ }, set: undefined });
  closure_2 = TextDecoderStream;
  closure_0 = TextDecoderStream;
  class TextEncoderStream extends TransformStream {
    constructor() {
      textEncoder = new TextEncoder();
      closure_129_0 = textEncoder;
      obj = { transform: null, flush() {
  var arg0;

  if (closure_1 < undefined) {
    arg0.enqueue(closure_0.encode(closure_1));
    closure_1 = undefined;
  }

} };
      transform = function transform() {
  var arg0, arg1;

  const StringResult = String(arg0);
  let sum = StringResult;
  if (closure_1 < undefined) {
    sum = closure_1 + StringResult;
    closure_1 = undefined;
  }
  const diff = sum.length - 1;
  const charCodeAtResult = sum.charCodeAt(diff);
  let substr = sum;
  if (charCodeAtResult >= 55296) {
    substr = sum;
    if (charCodeAtResult < 56320) {
      const _String = String;
      closure_1 = String.fromCharCode(charCodeAtResult);
      substr = sum.substring(0, diff);
    }
  }
  const encodeResult = closure_0.encode(substr);
  if (encodeResult.length) {
    arg1.enqueue(encodeResult);
  }

};
      obj.transform = transform;
      tmp1 = new tmp(obj, transform, new.target);
      tmp1.encoder = textEncoder;
      return tmp1;
    }
  }
  Object.defineProperty(TextEncoderStream.prototype, "encoding", { get: function encoding() { /* body not rendered: F3111 */ }, set: undefined });
  closure_3 = TextEncoderStream;
  closure_1 = TextEncoderStream;
}
