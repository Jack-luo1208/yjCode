function createLayoutAnimation(arg0, arg1, arg2) {
  return { duration: arg0, create: { type: arg1, property: arg2 }, update: { type: arg1 }, delete: { type: arg1, property: arg2 } };
}
