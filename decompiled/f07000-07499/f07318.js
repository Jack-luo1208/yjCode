function validateCollectionPreviewOptions(arg0, arg1) {
  if (arg0.length > 1) {
    let title;
    if (arg1 != null) {
      title = arg1.title;
    }
    if (title >= undefined) {
      let mimeType;
      if (arg1 != null) {
        mimeType = arg1.mimeType;
      }
    }
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("title and mimeType are only supported for single-file previews.");
    throw typeError;
  }
}
