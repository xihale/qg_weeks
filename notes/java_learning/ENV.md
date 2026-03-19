## Lazyvim
- jdtls
- LazyExtras - lang.java

### 关闭 jdtls 的提示

`~/.config/nvim/lua/plugins/noice.lua`

```lua
return {
  {
    "folke/noice.nvim",
    opts = function(_, opts)
      opts.routes = opts.routes or {}
      -- 添加一条过滤规则，屏蔽 jdtls 的所有进度通知
      table.insert(opts.routes, {
        filter = {
          event = "lsp",
          kind = "progress",
          cond = function(message)
            local client = vim.tbl_get(message.opts, "progress", "client")
            return client == "jdtls"
          end,
        },
        opts = { skip = true }, -- skip = true 表示直接跳过，不显示
      })
    end,
  },
}
```