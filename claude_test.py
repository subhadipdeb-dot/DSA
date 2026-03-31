import anthropic

client = anthropic.Anthropic(
    # defaults to os.environ.get("ANTHROPIC_API_KEY")
    api_key="my_api_key",
)

message = client.messages.create(
    model="claude-sonnet-4-6",
    max_tokens=20000,
    temperature=1,
    messages=[],
    thinking={
        "type": "disabled"
    }
)


def print(content):
    pass


print(message.content)








