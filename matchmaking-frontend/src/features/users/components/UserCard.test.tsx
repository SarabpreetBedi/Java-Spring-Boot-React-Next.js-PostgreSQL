import { render, screen } from '@testing-library/react';
import { UserCard } from './UserCard';

const mockUser = {
  id: 1,
  email: 'alice@example.com',
  displayName: 'Alice',
  photoUrl: null,
};

describe('UserCard', () => {
  it('renders user display name and email', () => {
    render(<UserCard user={mockUser} />);
    expect(screen.getByText('Alice')).toBeInTheDocument();
    expect(screen.getByText('alice@example.com')).toBeInTheDocument();
  });

  it('renders initial when no photo', () => {
    render(<UserCard user={mockUser} />);
    expect(screen.getByText('A')).toBeInTheDocument();
  });

  it('applies selected styling when selected', () => {
    const { container } = render(<UserCard user={mockUser} selected />);
    const article = container.querySelector('article');
    expect(article).toHaveClass('border-blue-500');
  });
});
