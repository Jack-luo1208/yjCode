function isImageType(arg0) {
  const obj = /^(jpeg|jpg|gif|png|bmp|webp|heic)$/i;
  return obj.test(arg0);
}
