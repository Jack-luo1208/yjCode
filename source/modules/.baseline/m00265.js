module.exports = function f267(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F3104 */ } };
  Object.defineProperty(exports, "TextDecoderStream", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F3105 */ } };
  Object.defineProperty(exports, "TextEncoderStream", obj1);
  class TextDecoderStream extends TransformStream {
    constructor(global, require) {
      textDecoder = new TextDecoder(global, require);
      closure_129_0 = textDecoder;
      obj = { transform: null, flush() { /* body not rendered: F8032 */ } };
      transform = function transform() { /* body not rendered: F8031 */ };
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
      obj = { transform: null, flush() { /* body not rendered: F8034 */ } };
      transform = function transform() { /* body not rendered: F8033 */ };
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
