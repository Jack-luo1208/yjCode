function convertSrcOrComponentToSrc(arg0) {
  if (closure_1_2().isValidElement(arg0)) {
    return closure_1_3.convertComponentSrcToImageSource(arg0);
  } else {
    const obj = { src: null };
    obj.src = arg0;
    return obj;
  }
}
