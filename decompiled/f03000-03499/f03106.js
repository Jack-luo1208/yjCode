function TextDecoderStream(arg0, arg1) {
  const textDecoder = new TextDecoder(arg0, arg1);
  closure_129_0 = textDecoder;
  const obj = { transform: null, flush() { /* body not rendered: F8032 */ } };
  function transform() { /* body not rendered: F8031 */ }
  obj.transform = transform;
  const tmp1 = new tmp(obj, arg1, transform);
  tmp1.decoder = textDecoder;
  return tmp1;
}
