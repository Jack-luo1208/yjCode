function f267(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F3104 */ } };
  Object.defineProperty(arg5, "TextDecoderStream", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F3105 */ } };
  Object.defineProperty(arg5, "TextEncoderStream", obj1);
  class TextDecoderStream extends TransformStream {
    constructor(arg0, arg1) {
      textDecoder = new TextDecoder(arg0, arg1);
      closure_129_0 = textDecoder;
      obj = { transform: null, flush() { /* body not rendered: F8032 */ } };
      transform = function transform() { /* body not rendered: F8031 */ };
      obj.transform = transform;
      tmp1 = new tmp(obj, arg1, transform);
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
