function TextEncoderStream() {
  const textEncoder = new TextEncoder();
  closure_129_0 = textEncoder;
  const obj = { transform: null, flush() { /* body not rendered: F8034 */ } };
  function transform() { /* body not rendered: F8033 */ }
  obj.transform = transform;
  const tmp1 = new tmp(obj, transform, new.target);
  tmp1.encoder = textEncoder;
  return tmp1;
}
