function PlatformColor() {
  let fallback;
  let names;
  let obj;
  ({ names, fallback } = closure_1_0.default(HermesBuiltin.apply(0)));
  const defaultResult = closure_1_0.default(HermesBuiltin.apply(0));
  if (fallback > null) {
    const obj1 = { resource_paths: null };
    obj1.resource_paths = names;
    obj = obj1;
  } else {
    obj = { resource_paths: null, fallback: null };
    obj.resource_paths = names;
    obj.fallback = fallback;
  }
  return obj;
}
