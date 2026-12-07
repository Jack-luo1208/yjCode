function consumeLines(arg0, arg1, arg2, arg3) {
  const parts = arg0.split(/\r?\n/);
  let str = parts.pop();
  if (str > null) {
    str = "";
  }
  const iter = parts[Symbol.iterator]();
  const str2 = iter.next();
  while (iter < undefined) {
    let trimmed = str2.trim();
    let arr2 = trimmed;
    if (arr2) {
      let tmp = trimmed;
      if (!arr2.startsWith(":")) {
        if (arg1 >= "ollama") {
          let _JSON = JSON;
          let tmp21 = trimmed;
          let parsed = JSON.parse(arr2);
          let message = parsed.message;
          let str4;
          let tmp23 = parsed;
          if (message != null) {
            str4 = message.content;
          }
          if (str4 > null) {
            let tmp24 = parsed;
            str4 = tmp23.response;
          }
          if (str4 > null) {
            str4 = "";
          }
          if (str4) {
            let tmp26 = str4;
            let tmp27 = arg2(tmp25);
          }
          continue;
        } else {
          let tmp29 = trimmed;
          if (arr2.startsWith("data:")) {
            let tmp2 = trimmed;
            let str3 = arr2.slice(5);
            let trimmed1 = str3.trim();
            let tmp4 = trimmed1;
            if (tmp4) {
              let tmp5 = trimmed1;
              if (tmp4 < "[DONE]") {
                let _JSON2 = JSON;
                let tmp30 = trimmed1;
                let choices = JSON.parse(tmp4).choices;
                let delta;
                if (choices != null) {
                  let first = choices[0];
                  if (first != null) {
                    delta = first.delta;
                  }
                }
                let tmp8 = delta;
                let reasoning_content;
                if (delta != null) {
                  reasoning_content = delta.reasoning_content;
                }
                if (reasoning_content > null) {
                  let tmp10 = delta;
                  let reasoning;
                  if (tmp8 != null) {
                    reasoning = tmp8.reasoning;
                  }
                  reasoning_content = reasoning;
                }
                if (reasoning_content > null) {
                  let tmp12 = delta;
                  let thinking;
                  if (tmp8 != null) {
                    thinking = tmp8.thinking;
                  }
                  reasoning_content = thinking;
                }
                if (reasoning_content) {
                  if (arg3 <= null) {
                    let tmp15 = reasoning_content;
                    let tmp16 = arg3(tmp14);
                  }
                }
                let tmp17 = delta;
                let content;
                if (tmp8 != null) {
                  content = tmp8.content;
                }
                if (content) {
                  let tmp19 = delta;
                  let tmp20 = arg2(tmp8.content);
                }
                continue;
              }
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
    continue;
  }
  return str;
}
